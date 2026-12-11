package com.hn.library.livedatabus

import androidx.lifecycle.*
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

object LiveDataBus {

    //一个事件对应一个LiveData
    private val eventMap = ConcurrentHashMap<String, StickLiveData<*>>()

    //一个事件对应多个页面
    private val lifecycleMap =
        ConcurrentHashMap<String, CopyOnWriteArrayList<LifecycleOwner>>()

    //一个页面对应多个事件
    private val eventTypeMap =
        ConcurrentHashMap<LifecycleOwner, CopyOnWriteArrayList<String>>()

    //获取对应事件的LiveData
    @JvmOverloads
    fun <T> with(eventName: String): StickLiveData<T> {
        var liveData = eventMap[eventName]

        if (liveData == null) {
            liveData = StickLiveData<T>(eventName)
            eventMap[eventName] = liveData
        }
        return liveData as StickLiveData<T>
    }

    //获取对应事件关联的页面集合
    private fun getLifecycleOwners(eventName: String): CopyOnWriteArrayList<LifecycleOwner> {
        var lifecycleOwners = lifecycleMap[eventName]
        if (lifecycleOwners == null) {
            lifecycleOwners = CopyOnWriteArrayList<LifecycleOwner>()
            lifecycleMap[eventName] = lifecycleOwners
        }
        return lifecycleOwners
    }

    //添加事件对应的页面
    private fun addLifecycleOwner(eventName: String, lifecycleOwner: LifecycleOwner) {
        val lifecycleOwners = getLifecycleOwners(eventName)
        if (!lifecycleOwners.contains(lifecycleOwner)) {
            lifecycleOwners.add(lifecycleOwner)
        }
    }

    //获取每一个页面对应的事件集合
    private fun getEventTypeList(lifecycleOwner: LifecycleOwner): CopyOnWriteArrayList<String> {
        var eventTypeList = eventTypeMap[lifecycleOwner]
        if (eventTypeList == null) {
            eventTypeList = CopyOnWriteArrayList<String>()
            eventTypeMap[lifecycleOwner] = eventTypeList
        }
        return eventTypeList
    }

    //为页面添加对应的事件
    private fun addEventType(eventName: String, lifecycleOwner: LifecycleOwner) {
        val eventTypeList = getEventTypeList(lifecycleOwner)
        if (!eventTypeList.contains(eventName)) {
            eventTypeList.add(eventName)
        }
    }

    private fun removeLifecycleOwner(owner: LifecycleOwner) {
        val eventTypes = eventTypeMap.remove(owner) ?: return
        eventTypes.forEach { eventType ->
            val owners = lifecycleMap[eventType] ?: return@forEach
            owners.remove(owner)
            val liveData = eventMap[eventType]
            liveData?.removeObservers(owner)
            if (owners.isEmpty()) {
                lifecycleMap.remove(eventType, owners)
                if (liveData != null && !liveData.hasObservers()) {
                    eventMap.remove(eventType, liveData)
                }
            }
        }
    }

    class StickLiveData<T>(private val eventName: String) : LiveData<T>() {

        internal var mStickData: T? = null
        internal var mVersion = 0

        fun setData(data: T) {
            setValue(data)
        }

        fun postData(data: T) {
            postValue(data)
        }

        fun setStickData(data: T) {
            mStickData = data
            setValue(data)
        }

        fun postStickData(data: T) {
            mStickData = data
            postValue(data)
        }

        override fun setValue(value: T) {
            mVersion++
            super.setValue(value)
        }

        override fun observe(owner: LifecycleOwner, observer: Observer<in T>) {
            observeStick(owner, observer, false)
        }

        fun observeStick(owner: LifecycleOwner, observer: Observer<in T>, stick: Boolean = true) {
            if (owner.lifecycle.currentState == Lifecycle.State.DESTROYED) return
            addLifecycleOwner(eventName, owner)
            addEventType(eventName, owner)
            // The same-package interface is only a marker and receives no lifecycle events.
            owner.lifecycle.addObserver(androidx.lifecycle.LifecycleEventObserver { source, event ->
                if (event == Lifecycle.Event.ON_DESTROY) {
                    removeLifecycleOwner(source)
                }
            })
            // Install cleanup before a sticky callback can synchronously destroy the owner.
            super.observe(owner, StickWarpObserver(this, observer, stick))
        }


    }

    //装饰者模式对原先的Observer进行包装
    class StickWarpObserver<T>(
            private val stickLiveData: StickLiveData<T>,
            private val observer: Observer<in T>,
            private val stick: Boolean//是否支持黏性事件
    ) : Observer<T> {

        //创建Observer时mLastVersion的默认赋值为LiveData的Version,规避黏性事件
        private var mLastVersion = stickLiveData.mVersion

        override fun onChanged(t: T) {
            if (mLastVersion >= stickLiveData.mVersion) {
                if (stick && stickLiveData.mStickData != null) {
                    observer.onChanged(t)
                }
                return
            }
            mLastVersion = stickLiveData.mVersion
            observer.onChanged(t)
        }
    }
}

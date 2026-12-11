package com.yuyin.live.ui.home

import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import java.util.concurrent.TimeUnit

/**
 * 一键召唤达人
 */
object EarCallUtil {

    var mCallStatus = false // 全局状态，true：有派单小窗   false：不应该有

    private var disposable: Disposable?= null
    var listener: OnEarCallListener?= null

    fun setEarCallListener(listener: OnEarCallListener){
        EarCallUtil.listener = listener
    }

    fun startCountDown(total: Long, next: (it: Long) -> Unit, complete: () -> Unit){
        disposable?.dispose()
        disposable = Observable.intervalRange(1, total, 0, 1, TimeUnit.SECONDS)
                .observeOn(AndroidSchedulers.mainThread())
                .doOnNext { next(it) }
                .doOnComplete { complete() }
                .subscribe()
    }

    fun releaseEarCall(){
        disposable?.dispose()
        mCallStatus = false
        listener = null
        disposable = null
    }
}
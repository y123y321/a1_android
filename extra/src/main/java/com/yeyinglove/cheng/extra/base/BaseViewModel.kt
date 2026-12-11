package com.yeyinglove.cheng.extra.base

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hn.library.userguide.newbieguide.util.LogUtil
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel : ViewModel() {

    /**
     * @param onError 如果设置了自定义异常处理，将不会调用BaseViewModel.handleError()
     */
    protected open fun launch(
        onError: ((e: Throwable) -> Unit)? = null,
        block: suspend CoroutineScope.() -> Unit,
    ) {
        viewModelScope.launch(
            context = CoroutineExceptionHandler { _, e ->
                LogUtil.w(e.message)
                if (onError != null) {
                    onError(e)
                } else {
                    handleError(e)
                }
            }, block = block
        )
    }

    /**
     * 统一异常处理
     */
    protected open fun handleError(e: Throwable) {
//        when (e) {
//            is ParsingException -> {
//                //json解析错误
//                ToastUtils.showShort("数据异常")
//            }
//
//            is TokenException -> {
//                //token过期
//                ToastUtils.showShort(e.message ?: "请重新登录")
//                MainViewModel.tokenTimeOut()
//            }
//
//            is ApiException -> {
//                //返回code非200
//                ToastUtils.showShort(e.message ?: "网络错误")
//                if (e.code == 407) {
//                    MainViewModel.updateApp()
//                }
//            }
//
//            is IOException -> {
//                ToastUtils.showShort("网络不给力，请稍候重试！")
//            }
//
//            else -> {
//                ToastUtils.showShort("网络错误")
//            }
//        }
    }
}

interface UiState
interface UiEvent
interface UiEffect

abstract class MviViewModel<State : UiState, Event : UiEvent, Effect : UiEffect> : BaseViewModel() {
    protected open val clickInterval: Long
        get() = 0
    private val initialState by lazy { createInitialState() }

    /**
     * uiState聚合页面的全部UI状态，view的唯一数据来源
     */
    private val _uiState = MutableStateFlow(initialState)

    val uiState: StateFlow<State> = _uiState

    /**
     * event包含用户与ui的交互（如点击操作），view发送event和viewModel交互
     * 和effect不同的是可以被多个订阅，并且有时效性（有人订阅时缓存策略才生效，repeatOnLifecycle会周期性取消订阅，事件会被丢弃）
     */
    private val _event = MutableSharedFlow<Event>()

    val event: SharedFlow<Event> = _event

    /**
     * effect事件带来的副作用，通常是 一次性事件 且 一对一的订阅关系
     * 例如：弹Toast、页面导航等
     */
    private val _effect = Channel<Effect>()

    val effect = _effect.receiveAsFlow()

    protected abstract fun createInitialState(): State
    protected abstract fun handleEvent(event: Event)

    init {
        viewModelScope.launch {
            event.collect {
                handleEvent(it)
            }
        }
    }

    private var lastPressedTime = 0L
    fun sendEvent(event: Event, timeMillis: Long = clickInterval) {
        if (timeMillis > 0) {
            val l = SystemClock.elapsedRealtime()
            if (l - lastPressedTime < timeMillis) return
            lastPressedTime = l
        }
        viewModelScope.launch {
            _event.emit(event)
        }
    }

    protected fun setState(reduce: State.() -> State) {
        val newState = _uiState.value.reduce()
        _uiState.value = newState
    }

    protected fun setEffect(effect: Effect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}
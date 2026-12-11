package com.hn.library.ext

import io.reactivex.Flowable
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2021/6/30 17:55
 * @Description:
 */
inline fun startCountDown(start:Long = 0,total:Long,crossinline next:(it:Long) -> Unit,crossinline complete:() -> Unit,unit:TimeUnit = TimeUnit.SECONDS) : Disposable =
        Observable.intervalRange(start, total, 0, 1,unit)
            .observeOn(AndroidSchedulers.mainThread())
            .doOnNext { next(it) }
            .doOnComplete { complete() }
            .subscribe()


inline fun startCountDown(total:Long,crossinline next:(it:Long) -> Unit,crossinline complete:() -> Unit,unit:TimeUnit = TimeUnit.SECONDS) : Disposable =
        Flowable.intervalRange(0, total, 0, 1,unit)
                .observeOn(AndroidSchedulers.mainThread())
                .doOnNext { next(it) }
                .doOnComplete { complete() }
                .subscribe()


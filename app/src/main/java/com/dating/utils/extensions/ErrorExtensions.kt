package com.dating.utils.extensions

import com.dating.BuildConfig


fun Throwable?.printErrorTrace() {
  if (BuildConfig.DEBUG) {
    this?.printStackTrace()
  }
}
package br.com.ada.hiltdependencyinjection.di

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

const val TAG = "DatabaseServiceTag"

@HiltAndroidApp
class HiltTutorialApplication: Application() {
}
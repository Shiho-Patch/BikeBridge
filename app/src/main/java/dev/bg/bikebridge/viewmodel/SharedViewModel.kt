package dev.bg.bikebridge.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bg.bikebridge.db.dao.PasskeyDao
import javax.inject.Inject

@HiltViewModel
class SharedViewModel @Inject constructor(
    _passkeyDao: PasskeyDao
): ViewModel() {
    val passkeyDao = _passkeyDao
}

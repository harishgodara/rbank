package com.rbank.feature.profile

import com.rbank.core.base.BaseViewModel

class ProfileViewModel : BaseViewModel<ProfileState, ProfileIntent, ProfileEffect>() {

    override fun createInitialState(): ProfileState = ProfileState

    override suspend fun handleIntent(intent: ProfileIntent) = Unit
}

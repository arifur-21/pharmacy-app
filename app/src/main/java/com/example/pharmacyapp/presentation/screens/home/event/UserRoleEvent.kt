package com.example.pharmacyapp.presentation.screens.home.event

import com.example.pharmacyapp.core.UserRoleConstants

sealed class UserRoleEvent {

    data class SelectRole(val role: UserRoleConstants): UserRoleEvent()
    data object RoleBtn: UserRoleEvent()
}
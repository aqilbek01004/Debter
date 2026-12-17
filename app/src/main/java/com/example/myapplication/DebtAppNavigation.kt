package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object AddPage
//
//@Composable
//fun DebtAppNavigation() {
//    val navController = rememberNavController()
//
//    NavHost(navController, startDestination = Home) {
//        composable<Home> {
//            HomePage(
//                debtList = { DebtModel(
//                    id = 0,
//                    fullName = "",
//                    owesMe = TODO(),
//                    amount = TODO(),
//                    note = TODO(),
//                    date = TODO()
//                ) },
//                onAddPress = {}
//            )
//        }
//
//        composable<AddPage> {
//            AddDebtPage()
//        }
//    }
//}
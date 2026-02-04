package com.example.fhirhealthviewer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fhirhealthviewer.ui.screens.PatientDetailsScreen
import com.example.fhirhealthviewer.ui.screens.PatientListScreen
import com.example.fhirhealthviewer.ui.viewmodel.PatientViewModel

@Composable
fun AppNavGraph(viewModel: PatientViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.PATIENT_LIST
    ) {
        composable(Routes.PATIENT_LIST) {
            PatientListScreen(
                viewModel = viewModel,
                onPatientClick = { patientId ->
                    navController.navigate("${Routes.PATIENT_DETAILS}/$patientId")
                }
            )
        }

        composable(
            route = "${Routes.PATIENT_DETAILS}/{patientId}",
            arguments = listOf(navArgument("patientId") { type = NavType.StringType })
        ) { backStackEntry ->
            val patientId = backStackEntry.arguments?.getString("patientId").orEmpty()

            PatientDetailsScreen(
                patientId = patientId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
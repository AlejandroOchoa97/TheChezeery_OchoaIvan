package ochoa.ivan.thecheezery.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ochoa.ivan.thecheezery.ui.screens.AddCombo
import ochoa.ivan.thecheezery.ui.screens.AddProduct
import ochoa.ivan.thecheezery.ui.screens.MenuScreen
import ochoa.ivan.thecheezery.ui.screens.ShowProducts
import ochoa.ivan.thecheezery.ui.screens.WelcomeScreen
import ochoa.ivan.thecheezery.viewModel.ComboViewModel
import ochoa.ivan.thecheezery.viewModel.ProductViewModel

@Composable
fun CheezeryNavigation(productViewModel: ProductViewModel, comboViewModel: ComboViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) { WelcomeScreen { navController.navigate(Routes.MENU) } }
        composable(Routes.MENU) {
            MenuScreen(
                onType = { navController.navigate("products/${Uri.encode(it)}") },
                onAddProduct = { navController.navigate(Routes.ADD_PRODUCT) },
                onCombos = { navController.navigate(Routes.COMBOS) }
            )
        }
        composable(
            Routes.PRODUCTS,
            arguments = listOf(navArgument("type") { type = NavType.StringType })
        ) { entry ->
            ShowProducts(Uri.decode(entry.arguments?.getString("type").orEmpty()), productViewModel) { navController.popBackStack() }
        }
        composable(Routes.ADD_PRODUCT) { AddProduct(productViewModel) { navController.popBackStack() } }
        composable(Routes.COMBOS) { AddCombo(productViewModel, comboViewModel) { navController.popBackStack() } }
    }
}

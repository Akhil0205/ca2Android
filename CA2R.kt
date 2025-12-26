package com.example.transitions

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.transitions.ui.theme.TransitionsTheme

class CA2R : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mainscreen()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Mainscreen() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "form"
    ) {

        composable("form") {
            WorkshopForm(navController)
        }

        composable("details/{title}/{id}/{sessions}") { backStackEntry ->
            WorkshopDetails(
                title = backStackEntry.arguments?.getString("title") ?: "",
                id = backStackEntry.arguments?.getString("id") ?: "",
                sessions = backStackEntry.arguments?.getString("sessions") ?: ""
            )
        }
    }
}
@Composable
fun WorkshopForm(navController: NavHostController) {

    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var workshopId by remember { mutableStateOf("") }
    var sessions by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Workshop Registration", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Workshop Title") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = workshopId,
            onValueChange = { workshopId = it },
            label = { Text("Workshop ID") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = sessions,
            onValueChange = { sessions = it },
            label = { Text("Number of Sessions") }
        )

        Spacer(modifier = Modifier.height(10.dp))
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isChecked = it }
        )
        Text("Confirm registration")


        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            if (sessions.isNotEmpty() && sessions.toInt() > 0 && isChecked) {
                navController.navigate(
                    "details/$title/$workshopId/$sessions"
                )
            } else {
                Toast.makeText(
                    context,
                    "Please completely fill the registration form",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("Submit")
        }
    }
}
@Composable
fun WorkshopDetails(title: String, id: String, sessions: String) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Workshop Details", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Title: $title")
        Text("Workshop ID: $id")
        Text("Sessions: $sessions")
    }
}
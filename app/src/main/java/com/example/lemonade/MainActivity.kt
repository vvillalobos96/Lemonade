package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    //Generate Random number here so that it doesn't change every iteration
                    val ranNum = (4..8).random() //1-5 lemon clicks
                    LemonadeApp(
                        runs = ranNum,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun LemonadeApp(runs: Int, modifier: Modifier = Modifier){
    LemonadeLayout(runs = runs)
}

@OptIn(ExperimentalMaterial3Api::class) //For the topAppBar
@Composable
fun LemonadeLayout(runs: Int, modifier: Modifier = Modifier){
    //Step holds the number of the current iteration of the current lifecycle of the lemon process
    var step by remember { mutableStateOf(1) }

    //numTimes holds the number of total iterations in the current cycle
    var numTimes by remember { mutableStateOf(runs) }

    if(step > numTimes){ //Once cycle is complete, reset variables, generate a new random number
        step  = 1
        numTimes = (4..8).random()
    }

    val image = when (step){
        1-> R.drawable.lemon_tree //first iteration will always be the tree
        numTimes - 1 -> R.drawable.lemon_drink //Second to last iteration will always be the drink
        numTimes -> R.drawable.lemon_restart //Last iteration will always be the empty glass
        else -> R.drawable.lemon_squeeze // Every other iteration will be a lemon
    }
    val descr = when (step){
        1-> R.string.dTree
        numTimes - 1 -> R.string.dDrink
        numTimes -> R.string.dGlass
        else -> R.string.dLemon
    }
    val subtext = when (step){
        1-> R.string.tree
        numTimes - 1 -> R.string.drink
        numTimes -> R.string.glass
        else -> R.string.lemon
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = Color(0xFFF9E44C)
                )
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = modifier
            ){

                Button(
                    onClick = {step = step + 1}, //Add to the step counter on each click
                    shape = RoundedCornerShape(40.dp), //had to be 40, not 4
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC3ECD2))) {

                    Image(
                        painter = painterResource(image),
                        contentDescription = stringResource(descr)
                        //, modifier = Modifier.border(width = 2.dp, color = Color(red = 105, green = 205, blue = 216), shape = RoundedCornerShape(4.dp))
                    )
                }
                Spacer(modifier = Modifier.height(30.dp)) //16 too small
                Text(
                    text = stringResource(subtext),
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp
                )
            }
        }
    }
}
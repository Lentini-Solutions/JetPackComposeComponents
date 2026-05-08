package com.example.jccomponents

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.jccomponents.ui.theme.JCComponentsTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCComponentsTheme {
                /*
                * delete parenthesis and call "{}" to instance "finish" method to
                * through "ContentMain" method.
                * */
                ContentMain {
                    finish()
                }
            }
        }
    }
}

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun ContentMain(onFinish: () -> Unit){

    //context current
    val context = LocalContext.current

    //auxiliary get resources
    val colorBar = LocalContext.current.getColor(R.color.purple_300)
    val message = stringResource(R.string.message_success_event)
    val exitStr = stringResource(R.string.action_exit)
    var fabPos by remember { mutableStateOf(FabPosition.End) }
    var showFab by remember { mutableStateOf(true) }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var expandedMenu by remember { mutableStateOf(false) }
    var openDialog by remember { mutableStateOf(false) }

    Scaffold(modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            BottomAppBar(containerColor = androidx.compose.ui.graphics.Color(colorBar)) {
                CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
                    IconButton(onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar(message)
                        }
                    }) {
                        Icon(Icons.Filled.Menu, contentDescription = "")
                    }
                }
                //genera la distancia para que los botones queden bien separados
                Spacer(Modifier.weight(1f))
                Box {
                    IconButton(onClick = {
                        expandedMenu = true
                    }){
                        Icon(Icons.Filled.MoreVert, contentDescription = "Options")
                    }
                    DropdownMenu(
                        expanded = expandedMenu,
                        onDismissRequest = { expandedMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(text = exitStr) },
                            onClick = {
                                expandedMenu = false
                                Toast.makeText(
                                    context,
                                    R.string.greeting_bye,
                                    Toast.LENGTH_SHORT)
                                    .show()
                                    onFinish()
                            })
                    }
                }
            }

        },
        floatingActionButton = {
            /*
            * animacion de fab que ocurre cuando se oculta o muestra el boton, la visibilidad
            * del mismo se maneja a traves de la propiedad "showFab"
            * */
            AnimatedVisibility(visible = showFab, enter = scaleIn(), exit = scaleOut()) {
                FloatingActionButton(onClick = {
                    fabPos = if(fabPos == FabPosition.Center){
                        FabPosition.End
                    }else{
                        FabPosition.Center
                    }
                }) {
                    Icon(Icons.Filled.SwapHoriz,
                        contentDescription = "Swipe Icon"
                    )
                }
            }

//            if(showFab){
//                FloatingActionButton(onClick = {
//                    fabPos = if(fabPos == FabPosition.Center){
//                        FabPosition.End
//                    }else{
//                        FabPosition.Center
//                    }
//                }) {
//                    Icon(Icons.Filled.SwapHoriz,
//                        contentDescription = "Swipe Icon"
//                    )
//                }
//            }
        },
        floatingActionButtonPosition = fabPos) { innerPadding ->
        Box(Modifier.fillMaxSize()) {
            ContentView(Modifier.padding(innerPadding)){ msg, isSwitchChecked, isDialogShow ->

                msg?.let {
                    scope.launch {
                        val result =snackbarHostState.showSnackbar(
                            message=msg,
                            actionLabel = context.getString(R.string.action_go),
                            duration = SnackbarDuration.Indefinite
                        )

                        when(result){
                            SnackbarResult.ActionPerformed -> {
                                Toast.makeText(context, context.getString(R.string.message_success_event), Toast.LENGTH_SHORT).show()
                            }
                            SnackbarResult.Dismissed -> {

                            }
                        }
                    }
                }

                isSwitchChecked?.let {
                    showFab = isSwitchChecked
                }

                isDialogShow?.let {
                    openDialog = isDialogShow
                }
            }

            if (openDialog) MyAlertDialog(){
                openDialog = false
            }
        }
    }
}

@Composable
private fun MyAlertDialog(onDismissRequest: () -> Unit){
    androidx.compose.material3.AlertDialog(
        title = {
            Text(text = "Cursos ANT")
        },
        text = {
            Text(text = "Domina Android")
        },
        onDismissRequest = {
            onDismissRequest()
        },
        confirmButton = {
            Button(onClick = { onDismissRequest() }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismissRequest() }) {
                Text("CANCEL")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JCComponentsTheme {
        /*Here, delete parenthesis to call "{}" lambda to pass onFinish method*/
        ContentMain {}
    }
}
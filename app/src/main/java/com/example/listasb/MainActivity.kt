package com.example.listasb

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.listasb.ui.theme.ListasBTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListasBTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                        innerPadding -> AppContent(
                    modifier = Modifier.padding(innerPadding)
                )
                }
            }
        }
    }
}

@Composable
fun AppContent(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "LstRentasContent") {
        composable("Login") { LoginContent(navController, modifier) }
        composable("menu") { MenuContent(navController, modifier) }
        composable("lstReservas") { LstReservasContent(navController, modifier) }
        composable("frmReservas") { frmReservasContent(navController, modifier) }
        composable("lstTrajes") { LstTrajesContent(navController, modifier) }
        composable("frmTrajes") { frmTrajesContent(navController, modifier) }
        composable("lstClientes") { LstClientesContent(navController, modifier) }
        composable("frmClientes") { frmClientesContent(navController, modifier) }
        composable("lstRentas") { LstRentasContent(navController, modifier) }
        composable("frmRentas") { frmRentasContent(navController, modifier) }
        composable("lstPagos") { LstPagosContent(navController, modifier) }
        composable("frmPagos") { frmPagosContent(navController, modifier) }
        composable("lstEmpleados") { LstEmpleadosContent(navController, modifier) }
        composable("frmEmpleados") { frmEmpleadosContent(navController, modifier) }

    }
}
@Composable
fun LoginContent(navController: NavHostController, modifier: Modifier) {
    val context = LocalContext.current

    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {

        Button(
            onClick = {
                val usuarioCorrecto = "Android"
                val contrasenaCorrecta = "12345"


                if (usuario == usuarioCorrecto && contrasena == contrasenaCorrecta) {

                    Toast.makeText(context, "¡Bienvenido, ${usuario}!", Toast.LENGTH_SHORT).show()
                    navController.navigate("menu")
                } else {

                    Toast.makeText(context, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Menu",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Inicio de Sesión",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Usuario:")
        TextField(
            value = usuario,
            onValueChange = { usuario = it },
            placeholder = { Text("Ingresa tu usuario") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Contraseña:")
        TextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            placeholder = { Text("Ingresa tu contraseña") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                val usuarioCorrecto = "Android"
                val contrasenaCorrecta = "12345"


                if (usuario == usuarioCorrecto && contrasena == contrasenaCorrecta) {

                    Toast.makeText(context, "¡Bienvenido, ${usuario}!", Toast.LENGTH_SHORT).show()
                    navController.navigate("menu")
                } else {

                    Toast.makeText(context, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Iniciar sesión")
        }
    }
}

@Composable
fun MenuContent(navController: NavHostController, modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("Login")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Login",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Text(
            text = "Menú",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))


        Button(
            onClick = {
                navController.navigate("frmReservas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Reservas")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("frmTrajes")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Trajes")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("frmClientes")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Clientes")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("frmRentas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Rentas")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("frmPagos")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Pagos")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("frmEmpleados")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .size(width = 150.dp, height = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {

            Text("Empleados")
        }
    }
}


@Composable
fun LstReservasContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}
@Composable
fun frmReservasContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}

@Composable
fun LstTrajesContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}
@Composable
fun frmTrajesContent(navController: NavHostController, modifier: Modifier) {


@Composable
fun LstClientesContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}
@Composable
fun frmClientesContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}

@Composable
fun LstRentasContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val idRenta: Int, val idCliente: Int, val idTraje: Int, val Descripcion: String, val fechaHoraInicio: String, val fechaHoraFin: String)
    val productos = remember {
        mutableStateListOf(
            Producto(1, 23, 8, "Traje bonito azul", "12/3/04","5/6/78"),
            Producto(1, 23, 8, "Traje bonito azul", "12/3/04","5/6/78"),
            Producto(1, 23, 8, "Traje bonito azul", "12/3/04","5/6/78")
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto(1, 23, 8, "Traje bonito azul", "12/3/04","5/6/78"),)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("idRenta", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("idCliente", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("idTraje", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Descripción", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("FechaHoraInicio", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("FechaHoraFin", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text("${producto.idRenta}", modifier = Modifier
                    .width(150.dp)
                )
                Text("${producto.idCliente}", modifier = Modifier
                    .width(100.dp)
                )
                Text("${producto.idTraje}", modifier = Modifier
                    .width(100.dp)
                )
                Text(producto.Descripcion, modifier = Modifier
                    .width(150.dp)
                )
                Text(producto.fechaHoraInicio, modifier = Modifier
                    .width(100.dp)
                )
                Text(producto.fechaHoraFin, modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}
@Composable
fun frmRentasContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}

@Composable
fun LstPagosContent(navController: NavHostController, modifier: Modifier) {
    data class Pagos(val idPago: Int, val idRenta: Int, val monto: Double, val Fecha: String, val metodoPago: String)
    val pagos = remember {
        mutableStateListOf(
            Pagos(1, 1, 2000.0, "09-10-2025" ,"Efectivo"),
            Pagos(2, 2, 1800.0, "10-10-2025" ,"Tarjeta"),
            Pagos(3, 3, 1500.0, "10-10-2025" ,"Efectivo")
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                pagos.add(Pagos(4, 4, 1700.0, "10-10-2025" ,"Tarjeta"))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Id Pago", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Id Renta", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Monto", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Fecha de Pago", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Metodo de Pago", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)

        }
        Divider()
        pagos.forEachIndexed { index, Pagos ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(
                    "${Pagos.idPago}", modifier = Modifier
                        .width(150.dp)
                )
                Text(
                    "$ ${Pagos.idRenta}", modifier = Modifier
                        .width(100.dp)
                )
                Text(
                    "x ${Pagos.monto}", modifier = Modifier
                        .width(100.dp)
                )
                Text(
                    "x ${Pagos.Fecha}", modifier = Modifier
                        .width(100.dp)
                )
                Text(
                    "x ${Pagos.metodoPago}", modifier = Modifier
                        .width(100.dp)
                )

                Button(onClick = {
                    pagos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                })
                {
                    Text("Eliminar")
                }

            }
        }

    }
}
@Composable
fun frmPagosContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}

@Composable
fun LstEmpleadosContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}
@Composable
fun frmEmpleadosContent(navController: NavHostController, modifier: Modifier) {
    data class Producto(val nombre: String, val precio: Double, val existencias: Int)
    val productos = remember {
        mutableStateListOf(
            Producto("Sponch Fresa", 23.0, 10),
            Producto("Emperador Combinado", 22.0, 10),
            Producto("Florentinas Cajeta", 20.0, 8)
        )
    }
    // productos[index] = Producto(nombre, precio, existencias)
    // productos[2] = Producto("Florentinas Fresa", 20.0, 5)
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .horizontalScroll(scrollState)
            .padding(8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Button(
            onClick = {
                navController.navigate("ventas")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Ventas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                productos.add(Producto("Canelitas", 21.0, 12))
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Agregar Producto Prueba",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text("Nombre", modifier = Modifier.width(150.dp), fontWeight = FontWeight.Bold)
            Text("Precio", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Existencias", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
            Text("Eliminar", modifier = Modifier.width(100.dp), fontWeight = FontWeight.Bold)
        }
        Divider()
        productos.forEachIndexed { index, producto ->
            val bgColor = if (index % 2 == 0) Color(0xFFF5F5F5) else Color.White

            Row (
                modifier = Modifier
                    .background(bgColor)
            ) {
                Text(producto.nombre, modifier = Modifier
                    .width(150.dp)
                )
                Text("$ ${producto.precio}", modifier = Modifier
                    .width(100.dp)
                )
                Text("x ${producto.existencias}", modifier = Modifier
                    .width(100.dp)
                )
                Button(onClick = {
                    productos.removeAt(index)
                    //Remueve en base al index del producto en la lista
                }) {
                    Text("Eliminar")
                }
            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun AppContentPreview() {
    ListasBTheme {
        AppContent()
    }
}
package com.example.examen_parcial1.composables


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen_parcial1.R

@Composable
fun pantalla2(modifier: Modifier = Modifier){
    var pantallaActual by remember { mutableStateOf(1) }

    Box(
        modifier = Modifier.fillMaxSize().background(colorResource(R.color.white)).systemBarsPadding(), contentAlignment = Alignment.Center
    ){
        Column(
            modifier =Modifier.fillMaxSize().padding(start = 25.dp, end = 25.dp, bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(0.5f)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = "Onion Math",
                    textAlign = TextAlign.Center,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }

            Column(
                modifier = Modifier.weight(1f)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(id = R.drawable.icono),
                    contentDescription = "Back",
                    modifier = Modifier.size(120.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Kyzamiz",
                    textAlign = TextAlign.Center,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Grade 4",
                    fontSize = 20.sp,
                    color = Color.Gray
                )

            }
            Row(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ), shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.shadow(elevation = 3.dp, shape = RoundedCornerShape(20.dp)).fillMaxWidth()
                ){
                    Icon(
                        painter = painterResource(id = R.drawable.advertencia),
                        contentDescription = "cursos",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp),
                        )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "Deadline is coming!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.width(60.dp))
                    Icon(
                        painter = painterResource(id = R.drawable.flecha),
                        contentDescription = "cursos",
                        tint = Color.LightGray,
                        modifier = Modifier.size(25.dp),
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(0.2f)
                    .fillMaxSize(),
                contentAlignment = Alignment.TopStart
            ){
                Text(
                    text = "Learning",
                    textAlign = TextAlign.Start,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .padding(bottom = 8.dp, top = 8.dp),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(id = R.drawable.tarjeta2),
                    contentDescription = "tarjeta de rana",
                    modifier = Modifier.fillMaxSize().clip(shape = RoundedCornerShape(15.dp)),
                    contentScale = ContentScale.Crop

                )

                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 30.dp, start = 20.dp)
                ) {
                    Text(
                        text = "Autumn Term",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Week 1",
                        fontSize = 16.sp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        ), shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.shadow(elevation = 3.dp, shape = RoundedCornerShape(20.dp))
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.play),
                            contentDescription = "Back",
                            tint = colorResource(R.color.morado),
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Start",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.morado)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .padding(bottom = 8.dp, top = 8.dp),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(id = R.drawable.tarjeta3),
                    contentDescription = "tarjeta de rana",
                    modifier = Modifier.fillMaxSize().clip(shape = RoundedCornerShape(15.dp)),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 30.dp, start = 20.dp)
                ) {
                    Text(
                        text = "Try for 7 Days",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Day 2",
                        fontSize = 16.sp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        ), shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.shadow(elevation = 3.dp, shape = RoundedCornerShape(20.dp))
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.play),
                            contentDescription = "Back",
                            tint = colorResource(R.color.azul),
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Start",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.azul)
                        )
                    }
                }
            }
        }
        Box( modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()) {

            Divider(
                modifier = Modifier.fillMaxWidth(),
                color = colorResource(R.color.gris_claro),
                thickness = 5.dp
            )

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier.padding(top = 5.dp)
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.cursos),
                            contentDescription = "cursos",
                            tint = Color.Gray,
                            modifier = Modifier.size(35.dp),

                            )
                        Text(
                            text = "Course",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                    }
                }

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier.padding(top = 7.dp)
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.carita),
                            contentDescription = "cursos",
                            tint = Color.Gray,
                            modifier = Modifier.size(27.dp)
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = "Me",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun Pantalla2Preview() {
    pantalla2()
}
package com.example.artsapce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import com.example.artsapce.ui.theme.ArtSapceTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSapceTheme{
                ArtSapce()
            }
        }
    }
}

@Composable
fun ArtSapce() {
    var obraActual by remember { mutableStateOf(value = 1) }

    Scaffold() { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.tertiaryContainer),
            color = MaterialTheme.colorScheme.background
        ) {
            when (obraActual) {
                1 -> {
                    ImagenYDetalleObra(
                        imagen = R.drawable.monalisa,
                        descripcionImagen = R.string.art,
                        titulo = R.string.mona_lisa,
                        artista = R.string.mona_lisa_artista,
                        anio = R.string.mona_lisa_anio,
                        onAnteriorClick = {
                            obraActual = 3
                        },
                        onSiguienteClick = {
                            obraActual = 2
                        }
                    )
                }

                2 -> {
                    ImagenYDetalleObra(
                        imagen = R.drawable.lanocheestrellada,
                        descripcionImagen = R.string.art,
                        titulo = R.string.la_noche_estrellada,
                        artista = R.string.la_noche_estrellada_artista,
                        anio = R.string.mona_lisa_anio,
                        onAnteriorClick = {
                            obraActual = 1
                        },
                        onSiguienteClick = {
                            obraActual = 3
                        }
                    )
                }

                3 -> {
                    ImagenYDetalleObra(
                        imagen = R.drawable.elgrito,
                        descripcionImagen = R.string.art,
                        titulo = R.string.el_grito,
                        artista = R.string.el_grito_artista,
                        anio = R.string.el_grito_anio,
                        onAnteriorClick = {
                            obraActual = 2
                        },
                        onSiguienteClick = {
                            obraActual = 1
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ImagenYDetalleObra(
    imagen: Int,
    descripcionImagen: Int,
    titulo: Int,
    artista: Int,
    anio: Int,
    onAnteriorClick: () -> Unit,
    onSiguienteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box (
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        )
        {
            Image(
                painter = painterResource(imagen),
                contentDescription = stringResource(descripcionImagen),
                modifier = Modifier.size(280.dp)
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_vertical)))

            Column(
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = stringResource(titulo),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_content)))

                Text(
                    text = stringResource(artista)
                )

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_content)))

                Text(
                    text = stringResource(anio)
                )
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_vertical)))

            Row {
                Button(
                    onClick = onAnteriorClick,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.button_corner_radius)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A4C93))
                ) {
                    Text(
                        text = stringResource(R.string.boton_anterior)
                    )
                }

                Spacer(modifier = Modifier.width(dimensionResource(R.dimen.button_spacer)))


                Button(
                    onClick = onSiguienteClick,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.button_corner_radius)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A4C93))
                ) {
                    Text(
                        text = stringResource(R.string.boton_siguiente)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ObraPreview() {
    ArtSapceTheme{
        ArtSapce()
    }
}
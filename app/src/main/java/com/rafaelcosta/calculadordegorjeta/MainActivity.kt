package com.rafaelcosta.calculadordegorjeta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rafaelcosta.calculadordegorjeta.ui.theme.CalculadorDeGorjetaTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadorDeGorjetaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculadorDeGorjetaApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CalculadorDeGorjetaApp(modifier: Modifier = Modifier) {
    var totalContaTextField by remember { mutableStateOf("") }
    var porcentagemGorjetaTextField by remember { mutableStateOf("") }
    var checkedState by remember { mutableStateOf(false) }
    val gorjeta = calcularGorjeta(
        totalContaTextField.toDoubleOrNull() ?: 0.0,
        porcentagemGorjetaTextField.toDoubleOrNull() ?: 15.0,
        checkedState
    )
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp)
            .verticalScroll(
                rememberScrollState()
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.calculador_de_gorjeta),
            modifier = modifier
                .align(Alignment.Start)
                .padding(bottom = 20.dp),
            fontSize = 20.sp,
        )
        CampoNumericoEditavel(
            value = totalContaTextField,
            onValueChange = { totalContaTextField = it },
            label = stringResource(R.string.total_da_conta),
            leadingIcon = R.drawable.money
        )
        CampoNumericoEditavel(
            value = porcentagemGorjetaTextField,
            onValueChange = { porcentagemGorjetaTextField = it },
            label = stringResource(R.string.porcentagen_gorjeta),
            leadingIcon = R.drawable.percent
        )
        ChaveArredondaGorjeta(
            checked = checkedState,
            onCheckedChange = { checkedState = it }
        )

        Text(
            stringResource(
                R.string.valor_da_gorjeta,
                gorjeta
            ),
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CampoNumericoEditavel(
    modifier: Modifier = Modifier,
    value: String = "",
    onValueChange: (String) -> Unit = {},
    label: String = "",
    leadingIcon : Int,
    keyboardOptions: KeyboardOptions =
        KeyboardOptions(
            keyboardType = KeyboardType.Number
        )
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp),
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = keyboardOptions,
        leadingIcon = {
            Icon(painterResource(id = leadingIcon), null)
        }
    )
}
@Composable
fun ChaveArredondaGorjeta(
    modifier: Modifier = Modifier,
    checked: Boolean = false,
    onCheckedChange : (Boolean)-> Unit ={},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .size(48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            stringResource(R.string.arredondar_gorjeta)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier= modifier
                .fillMaxWidth()
                .wrapContentWidth(Alignment.End)
        )
    }
}

private fun calcularGorjeta(valorConta: Double, porcentagem: Double = 15.0, checkedState: Boolean = false): String {
    var gorjeta = valorConta * (porcentagem / 100)
    if(checkedState){
        gorjeta = kotlin.math.ceil(gorjeta)
    }
    return NumberFormat.getCurrencyInstance().format(gorjeta)
}


package com.example.jccomponents

import android.webkit.URLUtil
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Shop
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.jccomponents.ui.theme.JCComponentsTheme
import androidx.compose.ui.Alignment

@Preview(showSystemUi = true)
@Composable
private fun ContentPreview(){
    JCComponentsTheme() {
        ContentView(Modifier.padding()) { _,_,_ ->}
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ContentView(modifier: Modifier, onContentEvent: (String?, Boolean?, Boolean?) -> Unit){

    val image = ContextCompat.getDrawable(LocalContext.current,R.drawable.blocky)
    var colorMain  by remember { mutableStateOf(Color.White) }
    val context = LocalContext.current

    Column(modifier
        .verticalScroll(rememberScrollState())
        .background(colorMain)
    ) {

        var isSwitchChecked by remember { mutableStateOf(true) }
        var visibilityCard by remember { mutableStateOf(true) }
        var imgUrl by remember {
            mutableStateOf("")
        }
        var focusColor by remember { mutableStateOf(Color.Cyan) }
        var emailValue by remember { mutableStateOf("") }
        var passwordValue by remember { mutableStateOf("") }
        var isPasswordVisible by remember { mutableStateOf(false) }
        var cpVisible by remember { mutableStateOf(true) }
        var selectedChip by remember { mutableStateOf(false) }
        var chipValue = "mail@mail.com"
        var sliderValue by remember { mutableFloatStateOf(0f) }
        var selectedIndex by remember { mutableIntStateOf(-1) }
        var countNotif by remember { mutableIntStateOf(0) }
        val buyMsg = stringResource(R.string.btn_buy_text)

        if(visibilityCard){

            Card(Modifier.padding(8.dp).fillMaxWidth()) {
                ConstraintLayout(
                    Modifier
                        .fillMaxWidth()
                        .padding(
                            start = dimensionResource(R.dimen.common_padding_default),
                            end = dimensionResource(R.dimen.common_padding_default),
                            top = dimensionResource(R.dimen.common_padding_default)
                        ))
                {

                    val (imgCard, tvTitle, btnBuy, btnSkip, tvDescription) = createRefs()

                    Image(bitmap = image!!.toBitmap().asImageBitmap(),
                        null,
                        modifier = Modifier
                            .constrainAs(imgCard){
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                            }
                            .size(dimensionResource(R.dimen.img_size)).background(Color.Cyan)
                    )

                    Text(text = stringResource(R.string.title_card),
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.constrainAs(tvTitle){
                            start.linkTo(imgCard.end, margin = 16.dp)
                            end.linkTo(parent.end)
                            top.linkTo(imgCard.top)
                            width = Dimension.fillToConstraints
                        }
                    )

                    Text(text = stringResource(R.string.description_card),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.constrainAs(tvDescription){
                            start.linkTo(tvTitle.start)
                            end.linkTo(tvTitle.end)
                            top.linkTo(tvTitle.bottom)
                            bottom.linkTo(imgCard.bottom)
                            width = Dimension.fillToConstraints
                        },
                        maxLines = 3, overflow = TextOverflow.Ellipsis
                    )

                    Button(
                        onClick = {
                            onContentEvent(buyMsg, null, null)
                        },
                        Modifier.constrainAs(btnBuy){
                        end.linkTo(parent.end)
                        top.linkTo(tvDescription.bottom)
                    }){
                        Icon(Icons.Default.Shop, contentDescription = null)
                        Text(text = buyMsg)
                    }

                    TextButton(
                        onClick = {
                            visibilityCard = false
                        }, Modifier.constrainAs(btnSkip){
                            end.linkTo(btnBuy.start)
                            top.linkTo(btnBuy.top)
                        }) {
                        Text(text = stringResource(R.string.btn_skip_text))
                    }
                }
            }
        }


        Card(Modifier.fillMaxWidth()
            .padding(dimensionResource(R.dimen.common_padding_default))) {

            ConstraintLayout(Modifier.fillMaxWidth()) {

                val (imageUrl, cForm) = createRefs()

                GlideImage(
                    model = imgUrl.ifEmpty { "https://kotlinlang.org/docs/images/mascot-in-action.png" },
                    contentDescription = null,
                    Modifier
                        .constrainAs(imageUrl){
                            top.linkTo(parent.top)
                        }
                        .fillMaxWidth()
                        .background(Color.Cyan)
                        .height(128.dp),
                    loading = placeholder(R.drawable.ic_waiting),
                    failure = placeholder(R.drawable.ic_broken_image),
                    contentScale = ContentScale.Crop,
                ){ cache ->
                    cache.diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                }

                Column(Modifier
                    .constrainAs(cForm){
                        top.linkTo(imageUrl.bottom)
                    }
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.common_padding_default))
                ) {
                    Text(text = stringResource(R.string.title_card),
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.fillMaxWidth()
                    )

                    //TextField para el email
                    OutlinedTextField(
                        value = emailValue,
                        onValueChange = { emailValue = it },
                        Modifier
                            .fillMaxWidth()
                            .padding(top = dimensionResource(R.dimen.common_padding_x_large))
                            .onFocusChanged { focus ->
                                focusColor = if (focus.isFocused) Color.Magenta else Color.White
                            },
                        label = {
                            Text(text = stringResource(R.string.hint_email))
                        },
                        trailingIcon = {
                            if(emailValue != ""){
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = null,
                                    modifier = Modifier.clickable{ emailValue = "" }
                                )
                            }
                        },
                        //show unique 1 line textfield (different as textarea)
                        singleLine = true,
                        //show keyboard to write email text
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    //TextField para la URL
                    OutlinedTextField(value = imgUrl, onValueChange = { imgUrl = it },
                        singleLine = true, label = {
                            Text(text = stringResource(R.string.text_img_view))
                        },
                        modifier = Modifier
                            .padding(top = dimensionResource(R.dimen.common_padding_default))
                            .fillMaxWidth()
                        ,
                        trailingIcon = {
                            if(imgUrl != ""){
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = null,
                                    modifier = Modifier.clickable{ imgUrl = "" }
                                )
                            }
                        },
                        isError = imgUrl.isNotEmpty() && !URLUtil.isValidUrl(imgUrl),
                        supportingText = {
                            Text(
                                text = if(!URLUtil.isValidUrl(imgUrl))
                                stringResource(R.string.error_str_url_required)
                                else stringResource(R.string.required_text)
                            )
                        }
                    )

                    //Password
                    OutlinedTextField(
                        value = passwordValue, onValueChange = { passwordValue = it },
                        label = {
                            Text(text = stringResource(R.string.password_text))
                        },
                        modifier = Modifier
                            .padding(top = dimensionResource(R.dimen.common_padding_default))
                            .fillMaxWidth(),
                        singleLine = true,
                        trailingIcon = {
                            Icon(if(isPasswordVisible)
                                Icons.Default.VisibilityOff
                                    else Icons.Default.Visibility, contentDescription = null,
                                    modifier = Modifier
                                        .clickable{ isPasswordVisible = !isPasswordVisible  })
                        },
                        visualTransformation = if(isPasswordVisible)
                            VisualTransformation.None
                        else PasswordVisualTransformation(),
                        enabled = isSwitchChecked)

                    //checkbox and Row Content components
                    Row(Modifier
                        .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    )
                    {
                        Checkbox(checked = isSwitchChecked,
                            onCheckedChange = { isSwitchChecked = it })
                        Text(text = stringResource(R.string.enable_password_text))
                        Spacer(Modifier.weight(1f, true))
                        Text(text = stringResource(
                                if (isSwitchChecked) R.string.hide_fab else R.string.show_fab)
                        )
                        Switch(
                            checked = isSwitchChecked,
                            onCheckedChange = { current ->
                                isSwitchChecked = current
                                onContentEvent(null, isSwitchChecked, null)
                            },
                            modifier =
                                Modifier
                                    .padding(dimensionResource(
                                        R.dimen.common_padding_min)
                                    )
                        )
                    }

                    //InputChip
                    if(cpVisible){
                        InputChip(

                            selected = selectedChip,
                            label = { Text(text = stringResource(R.string.email_user)) },
                            onClick = {
                                selectedChip = !selectedChip
                                Toast.makeText(
                                    context,
                                    chipValue,
                                    Toast.LENGTH_SHORT)
                                    .show()
                            },
                            avatar = {
                                if(selectedChip)
                                    Icon(Icons.Default.Done, contentDescription = null)
                                else null
                            },
                            trailingIcon = {
                                Icon(Icons.Default.Clear, contentDescription = null)
                                Modifier.clickable{
                                    cpVisible = false
                                }
                            }
                        )
                    }

                    //Slider
                    Slider(
                        value = sliderValue,
                        onValueChange = {
                            sliderValue = it
                        },
                        valueRange = 0f..10f,
                        steps = 9,
                        modifier = Modifier.padding(top = dimensionResource(R.dimen.common_padding_default)),
                        onValueChangeFinished = {
                            //this is only to show value, is not practice
                            Toast.makeText(context, "$sliderValue", Toast.LENGTH_SHORT).show()
                        }
                    )

                    //Divider
                    HorizontalDivider(Modifier.fillMaxWidth().padding(vertical = dimensionResource(R.dimen.common_padding_default)))

                    //Button`s Group
                    val colors = listOf(stringResource(R.string.text_red_btn),stringResource(R.string.text_blue_btn),stringResource(R.string.btn_text_green))
                    colorMain = when(selectedIndex){
                        0 -> Color.Red
                        1 -> Color.Blue
                        2 -> Color.Green
                        else -> Color.Transparent
                    }
                    Row(Modifier
                        .fillMaxWidth()
                        .padding(top = dimensionResource(R.dimen.common_padding_default)),
                        horizontalArrangement = Arrangement.Center ) {
                        SingleChoiceSegmentedButtonRow {
                            colors.forEachIndexed { index, label ->
                                SegmentedButton(shape = SegmentedButtonDefaults.itemShape(
                                    index= index,
                                    count = colors.size),
                                    onClick = {
                                        selectedIndex = index
                                    },
                                    selected = index == selectedIndex,
                                    label = {
                                        Text(text = label)
                                    })
                            }
                        }
                    }

                    //Badges
                    BadgedBox(modifier = Modifier.padding(top = dimensionResource(R.dimen.common_padding_default)),
                        badge = {
                            if(countNotif > 0){
                                Badge {
                                    Text(text = "$countNotif")
                                }
                            }
                        }

                    ){
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = null,
                            modifier = Modifier.clickable {
                                onContentEvent(null, null, true)
                            }
                        )
                    }

                    Box(Modifier.fillMaxWidth(), Alignment.CenterEnd) {
                        Button(
                            onClick = { countNotif += 1 },
                            Modifier
                                .padding(vertical = dimensionResource(R.dimen.common_padding_default))
                                .padding(bottom = dimensionResource(R.dimen.common_padding_extra_default)))
                        {
                            Text(text = "OK")
                        }
                    }
                }
            }
        }
    }
}
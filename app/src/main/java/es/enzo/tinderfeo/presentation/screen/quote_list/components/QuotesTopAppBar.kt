package es.enzo.tinderfeo.presentation.screen.quote_list.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import es.enzo.tinderfeo.R
import es.enzo.tinderfeo.ui.theme.TinderFeoTheme

@Composable
fun QuotesTopAppBar(
    modifier: Modifier = Modifier,
    isFavouriteOn: Boolean,
    onMenu: () -> Unit = {},
    onRandom: () -> Unit = {},
    onFavourite: () -> Unit = {},
    onSearch: () -> Unit = {},
    onSettings: () -> Unit = {},
    onAbout: () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null
) {
    var moreVertMenuExpanded by remember { mutableStateOf(false) }
    MediumTopAppBar(
        modifier = modifier,
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                text = stringResource(R.string.app_name),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = { onMenu() }) {
                Icon(
                    painter = painterResource(R.drawable.baseline_menu_24),
                    contentDescription = "Menu"
                )
            }
        },
        actions = {
            IconButton(onClick = { onRandom() }) {
                Icon(
                    painter = painterResource(R.drawable.outline_casino_24),
                    contentDescription = "Casino"
                )
            }
            IconButton(onClick = { onFavourite() }) {
                val IconId = if(isFavouriteOn) R.drawable.baseline_favorite_24
                else R.drawable.baseline_favorite_border_24
                Icon(
                    painter = painterResource(IconId),
                    contentDescription = "Favourite"
                )
            }
            IconButton(onClick = { onSearch() }) {
                Icon(
                    painter = painterResource(R.drawable.baseline_search_24),
                    contentDescription = "Search"
                )
            }
            Box {
                IconButton(onClick = {
                    moreVertMenuExpanded = true
                }) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_more_vert_24),
                        contentDescription = "More"
                    )
                }
                DropdownMenu(
                    expanded = moreVertMenuExpanded,
                    onDismissRequest = { moreVertMenuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Settings") },
                        onClick = {
                            moreVertMenuExpanded = false
                            onSettings()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.about)) },
                        onClick = {
                            moreVertMenuExpanded = false
                            onAbout()
                        }
                    )
                }
            }
        }
    )
}

@Preview
@Composable
private fun QuotesTopAppBarPreview() {
    TinderFeoTheme(darkTheme = true) {
        Surface {
            QuotesTopAppBar(isFavouriteOn = true)
        }
    }
}
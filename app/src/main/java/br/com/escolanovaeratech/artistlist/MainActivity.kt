package br.com.escolanovaeratech.artistlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.escolanovaeratech.artistlist.ui.theme.ArtistlistTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtistlistTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(WindowInsets.safeDrawing.asPaddingValues()),
                    color = MaterialTheme.colorScheme.background,
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(WindowInsets.safeDrawing.asPaddingValues()),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        val picasso = Artist(
                            name = "Pablo Picasso",
                            lastSeenOnline = "3 min",
                            image = R.drawable.ic_pablo_picasso,
                            art = R.drawable.ic_beijo
                        )

                        val leonardo = Artist(
                            name = "Leonardo da Vinci",
                            lastSeenOnline = "4 min",
                            image = R.drawable.ic_leonardo_da_vinci,
                            art = R.drawable.ic_mona_lisa
                        )

                        val salvador = Artist(
                            name = "Salvador Dali",
                            lastSeenOnline = "5 min",
                            image = R.drawable.ic_salvador_dali,
                            art = R.drawable.ic_persistence_of_memory
                        )


                        val vanGogh = Artist(
                            name = "Vicent Van Gogh",
                            lastSeenOnline = "3 min",
                            image = R.drawable.ic_vincent_van_gogh,
                            art = R.drawable.ic_starry_night,
                        )

                        val artists = listOf(vanGogh, leonardo, salvador, picasso)

                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            items(artists){ artist ->
                                ArtistCard(artist)
                            }
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun ArtistCard(artist: Artist) {

    Column(
        modifier = Modifier
            .padding(8.dp),
    ) {
    Row(
        modifier = Modifier
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.FillWidth,
            painter = painterResource( artist.image),
            contentDescription = "Artist Image"
        )
        Column(
            modifier = Modifier
                .padding(8.dp)
        ) {
            Text(
                text = artist.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(artist.lastSeenOnline)

            }
        }
        Card(
            modifier = Modifier
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(shape = RoundedCornerShape(2.dp)),
            contentScale = ContentScale.Crop,
            painter = painterResource(artist.art),
            contentDescription = "Art image"
            )
        }
    }
}

data class Artist(
    @param:DrawableRes val image: Int,
    @param:DrawableRes val art: Int,
    val name: String,
    val lastSeenOnline: String
)

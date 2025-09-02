package com.mogeni.murzik.ui.theme

import android.content.ContentUris
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mogeni.murzik.R
import com.mogeni.murzik.data.Song

@Composable
fun SongList(
    songs: List<Song>,
//    position: Int,
    onSongClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // Implementation of the SongList UI goes here
    LazyColumn(
        modifier = modifier.fillMaxWidth()
    ) {
        itemsIndexed(items = songs){
            index,song ->
            SongListItem(
                song = song,
                onItemClick = {
                    onSongClick(index)
                }
            )
        }
    }
}

@Composable
fun SongListItem(song: Song, onItemClick: () -> Unit) {
    val albumArtUri = ContentUris.withAppendedId(
        Uri.parse("content://media/external/audio/albumart"),
        song.albumId
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick() }
            .padding(8.dp)
            .height(72.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Implementation of each song item UI goes here
        AsyncImage(
            model = albumArtUri,
            contentDescription = null,
            modifier = Modifier
//                .height(64.dp)
//                .padding(end = 8.dp)
                .size(56.dp)
                .clip(CircleShape)
                .background(Color(color = 0x33000000)),
            contentScale = ContentScale.Crop,
            error = painterResource(R.drawable.baseline_music_note_24),
            placeholder = painterResource(R.drawable.baseline_music_note_24)
        )
        Column (
            modifier = Modifier
                .padding(start = 12.dp)
        ) {
            Text(
                text = song.title.orEmpty(),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = song.artist.orEmpty(),
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = Color(0xffbbbbbb)
            )
        }
    }
}
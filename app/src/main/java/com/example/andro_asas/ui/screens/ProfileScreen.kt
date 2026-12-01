package com.example.andro_asas.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.andro_asas.data.UserProfile
import com.example.andro_asas.ui.theme.*

@Composable
fun ProfileScreen(
    profile: UserProfile,
    onSaveProfile: (String, String, String) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isEditing by remember { mutableStateOf(false) }
    var name by remember(profile) { mutableStateOf(profile.fullName) }
    var bio by remember(profile) { mutableStateOf(profile.bio) }
    var phone by remember(profile) { mutableStateOf(profile.phone) }
    var showSuccessMessage by remember { mutableStateOf(false) }

    val initialLetter = if (name.isNotBlank()) name.trim().first().uppercase() else "U"

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Inisial Avatar (Placeholder R-23)
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .background(PinePrimary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initialLetter,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = CardWarm
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = if (name.isNotBlank()) name else "Nama Pengguna",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark
        )
        Text(
            text = profile.email,
            fontSize = 14.sp,
            color = InkMuted
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardWarm),
            border = BorderStroke(1.dp, BorderWarm),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Detail Akun",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = InkDark
                    )

                    IconButton(onClick = {
                        if (isEditing) {
                            onSaveProfile(name, bio, phone)
                            showSuccessMessage = true
                            isEditing = false
                        } else {
                            isEditing = true
                            showSuccessMessage = false
                        }
                    }) {
                        Icon(
                            imageVector = if (isEditing) Icons.Default.Save else Icons.Default.Edit,
                            contentDescription = if (isEditing) "Simpan" else "Ubah Profil",
                            tint = PinePrimary
                        )
                    }
                }

                if (showSuccessMessage) {
                    Text(
                        text = "Perubahan profil sudah disimpan.",
                        color = SuccessGreen,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (isEditing) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nama Lengkap") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Nomor Telepon") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = bio,
                        onValueChange = { bio = it },
                        label = { Text("Bio Ringkas") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                } else {
                    ProfileFieldItem(label = "Nama", value = if (name.isNotBlank()) name else "(Kosong)")
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileFieldItem(label = "Nomor Telepon", value = if (phone.isNotBlank()) phone else "(Belum diisi)")
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileFieldItem(label = "Bio", value = if (bio.isNotBlank()) bio else "(Belum diisi)")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
        ) {
            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Keluar", modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Keluar Sesi", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun ProfileFieldItem(label: String, value: String) {
    Column {
        Text(text = label, fontSize = 12.sp, color = InkMuted)
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = InkDark,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

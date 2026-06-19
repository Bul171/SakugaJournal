package com.nabil0035.animescenesakugajournal

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.credentials.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.nabil0035.animescenesakugajournal.local.SakugaDatabase
import com.nabil0035.animescenesakugajournal.remote.ApiClient
import com.nabil0035.animescenesakugajournal.repository.SakugaRepository
import com.nabil0035.animescenesakugajournal.screen.MainScreen
import com.nabil0035.animescenesakugajournal.viewmodel.ViewModelFactory
import com.nabil0035.animescenesakugajournal.viewmodel.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = SakugaDatabase.getDatabase(this)
        val repository = SakugaRepository(db.sakugaDao(), ApiClient.instance)
        val factory = ViewModelFactory(repository)

        setContent {
            MainScreen(viewModel<MainViewModel>(factory = factory))
        }
    }
}

suspend fun signIn(context: Context, onResult: (String) -> Unit) {
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(false)
        .setServerClientId(Constants.WEB_CLIENT_ID)
        .build()

    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

    try {
        val credentialManager = CredentialManager.create(context)
        val result = credentialManager.getCredential(context, request)
        val credential = result.credential
        if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            val googleId = GoogleIdTokenCredential.createFrom(credential.data)
            onResult(googleId.id)
        }
    } catch (e: Exception) {
        Log.e("SIGN-IN", "Error: ${e.message}")
        withContext(Dispatchers.Main) {
            Toast.makeText(context, "Login Gagal: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}
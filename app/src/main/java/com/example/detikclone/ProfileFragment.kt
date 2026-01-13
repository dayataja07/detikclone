package com.example.detikclone

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.detikclone.databinding.FragmentProfileBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Firebase Auth
        firebaseAuth = FirebaseAuth.getInstance()

        // Initialize Google Sign-In Client
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso)

        binding.btnLoginOrRegister.setOnClickListener {
            startActivity(Intent(requireContext(), LoginActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            // First, sign out from Firebase
            firebaseAuth.signOut()

            // Then, sign out from Google to clear the cached account
            googleSignInClient.signOut().addOnCompleteListener {
                // Update UI after sign out is complete
                updateUI()
            }
        }
    }

    private fun updateUI() {
        val user = firebaseAuth.currentUser
        if (user != null) {
            // User is logged in
            binding.loggedInView.visibility = View.VISIBLE
            binding.loggedOutView.visibility = View.GONE

            binding.tvName.text = user.displayName ?: "Pengguna"
            binding.tvEmail.text = user.email
            // You can use a library like Glide or Picasso to load the user's profile picture
            // binding.ivProfile.setImageResource(R.drawable.ic_person)
        } else {
            // User is logged out
            binding.loggedInView.visibility = View.GONE
            binding.loggedOutView.visibility = View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
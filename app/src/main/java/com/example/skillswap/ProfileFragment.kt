import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.skillswap.LoginActivity
import com.example.skillswap.R

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // Find views
        val profileImage: ImageView = view.findViewById(R.id.profile_image)
        val btnLogout: Button = view.findViewById(R.id.btn_logout)

        // Handle profile image click
        profileImage.setOnClickListener {
            // Toggle logout button visibility
            if (btnLogout.visibility == View.GONE) {
                btnLogout.visibility = View.VISIBLE
            } else {
                btnLogout.visibility = View.GONE
            }
        }

        // Handle logout button click
        btnLogout.setOnClickListener {
            val intent = Intent(requireContext(), LoginActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        return view
    }
}
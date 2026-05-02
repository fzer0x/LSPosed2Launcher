package sox.fzer0x.lsposed2launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import java.io.IOException

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val command = "am broadcast -a android.telephony.action.SECRET_CODE -d android_secret_code://5776733"
            Runtime.getRuntime().exec(arrayOf("su", "-c", command))
        } catch (e: IOException) {
            e.printStackTrace()
        }

        finish()
        android.os.Process.killProcess(android.os.Process.myPid())
    }
}

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity
import azb.medium.demo_security.DeviceAdminReceiver

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val admin = ComponentName(this, DeviceAdminReceiver::class.java)

        if (dpm.isDeviceOwnerApp(packageName)) {

            try {

                dpm.setGlobalSetting(admin, Settings.Global.ADB_ENABLED, "1")


                dpm.setGlobalSetting(admin, "usb_configuration", "mtp")

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }
}
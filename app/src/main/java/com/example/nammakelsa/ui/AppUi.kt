package com.example.nammakelsa.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.core.content.ContextCompat
import com.example.nammakelsa.R
import com.example.nammakelsa.data.Worker

object AppUi {
    val skills = listOf("Painter", "Tiler", "Gardener", "Plumber", "Electrician", "Carpenter", "Mason", "Cleaner")
    
    val demoWorkers = listOf(
        Worker(id = "W001", name = "Ramesh Kumar", phone = "9876543210", role = "Painter", salary = 800, city = "Bangalore", area = "Jayanagar", lat = 12.9716, lng = 77.5946, experience = "5 years", description = "Expert in interior painting.", available = true),
        Worker(id = "W002", name = "Suresh Gowda", phone = "9876543211", role = "Plumber", salary = 700, city = "Bangalore", area = "Indiranagar", lat = 12.9820, lng = 77.6100, experience = "4 years", description = "Leakage and pipe specialist.", available = true),
        Worker(id = "W003", name = "Anitha", phone = "9876543212", role = "Gardener", salary = 650, city = "Bangalore", area = "Koramangala", lat = 12.9500, lng = 77.5800, experience = "6 years", description = "Garden maintenance expert.", available = true),
        Worker(id = "W004", name = "Mahesh", phone = "9876543213", role = "Electrician", salary = 900, city = "Bangalore", area = "Whitefield", lat = 12.9300, lng = 77.6200, experience = "7 years", description = "Home electrical wiring specialist.", available = false)
    )

    fun screen(context: Context, title: String, subtitle: String? = null): LinearLayout {
        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24.dp(context), 24.dp(context), 24.dp(context), 24.dp(context))
            setBackgroundColor(ContextCompat.getColor(context, R.color.background))
        }
        root.addView(TextView(context).apply {
            text = title
            textSize = 28f
            setTextColor(ContextCompat.getColor(context, R.color.text_main))
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        })
        if (subtitle != null) {
            root.addView(TextView(context).apply {
                text = subtitle
                textSize = 15f
                setTextColor(ContextCompat.getColor(context, R.color.text_muted))
                setPadding(0, 8.dp(context), 0, 16.dp(context))
            })
        }
        return root
    }

    fun scrollScreen(context: Context, title: String, subtitle: String? = null): ScrollView {
        val sv = ScrollView(context)
        sv.addView(screen(context, title, subtitle))
        return sv
    }

    fun button(context: Context, label: String, onClick: () -> Unit): Button {
        return Button(context).apply {
            text = label
            isAllCaps = false
            setOnClickListener { onClick() }
        }
    }

    fun field(context: Context, hintText: String, textValue: String = ""): EditText {
        return EditText(context).apply {
            hint = hintText
            setText(textValue)
            setSingleLine()
        }
    }

    fun card(context: Context): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            background = ContextCompat.getDrawable(context, R.drawable.card_background)
            setPadding(16.dp(context), 16.dp(context), 16.dp(context), 16.dp(context))
            val margin = 10.dp(context)
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(0, margin, 0, margin)
            layoutParams = lp
        }
    }

    fun chip(context: Context, label: String, onClick: () -> Unit): TextView {
        return TextView(context).apply {
            text = label
            textSize = 14f
            gravity = Gravity.CENTER
            try {
                background = ContextCompat.getDrawable(context, R.drawable.chip_background)
            } catch (e: Exception) {
                setBackgroundColor(Color.LTGRAY)
            }
            setTextColor(ContextCompat.getColor(context, R.color.primary_dark))
            setPadding(14.dp(context), 8.dp(context), 14.dp(context), 8.dp(context))
            setOnClickListener { onClick() }
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(0, 0, 8.dp(context), 8.dp(context))
            layoutParams = lp
        }
    }

    fun workerCard(context: Context, worker: Worker, showCall: Boolean = true, onView: () -> Unit): View {
        return card(context).apply {
            addView(TextView(context).apply {
                text = worker.name
                textSize = 20f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })
            addView(TextView(context).apply {
                text = "${worker.role}  |  Rs.${worker.salary}/day  |  ${worker.location}"
                textSize = 15f
            })
            addView(TextView(context).apply {
                text = if (worker.available) "Available Today" else "Not available"
                setTextColor(ContextCompat.getColor(context, if (worker.available) R.color.primary else R.color.danger))
            })
            addView(button(context, "View Profile", onView))
            if (showCall) addView(button(context, "Call Worker") { dial(context, worker.phone) })
        }
    }

    fun photoPlaceholder(context: Context, label: String): ImageView {
        return ImageView(context).apply {
            setBackgroundColor(Color.rgb(229, 225, 215))
            contentDescription = label
            minimumHeight = 110.dp(context)
            setImageResource(android.R.drawable.ic_menu_gallery)
            setPadding(24.dp(context), 24.dp(context), 24.dp(context), 24.dp(context))
        }
    }

    fun dial(context: Context, phoneNum: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply { data = Uri.parse("tel:$phoneNum") }
        context.startActivity(intent)
    }

    fun toast(context: Context, message: String) = Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

    fun Activity.open(target: Class<*>) = startActivity(Intent(this, target))

    private fun Int.dp(context: Context): Int = (this * context.resources.displayMetrics.density).toInt()
}

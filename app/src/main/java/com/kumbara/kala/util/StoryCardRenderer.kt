package com.kumbara.kala.util

import android.graphics.*
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StoryCardRenderer @Inject constructor() {

    companion object {
        private const val CARD_SIZE = 1080
        private const val PADDING = 60
        private const val CORNER_RADIUS = 24f
    }

    suspend fun renderCard(
        productImagePath: String,
        benefitText: String,
        artisanName: String,
        artisanPhone: String,
        templateId: String = "default",
        fontScale: Float = 1.0f,
        textPositionY: Float = 0.65f
    ): Bitmap = withContext(Dispatchers.Default) {
        val card = Bitmap.createBitmap(CARD_SIZE, CARD_SIZE, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(card)

        // Draw background
        drawBackground(canvas, templateId)

        // Draw product image
        drawProductImage(canvas, productImagePath)

        // Draw gradient overlay
        drawGradientOverlay(canvas, templateId)

        // Draw benefit text
        drawBenefitText(canvas, benefitText, fontScale, textPositionY)

        // Draw artisan info
        drawArtisanInfo(canvas, artisanName, artisanPhone)

        // Draw branding
        drawBranding(canvas, templateId)

        card
    }

    private fun drawBackground(canvas: Canvas, templateId: String) {
        val colors = getTemplateColors(templateId)
        val paint = Paint().apply {
            shader = LinearGradient(
                0f, 0f, canvas.width.toFloat(), canvas.height.toFloat(),
                colors.first, colors.second, Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, canvas.width.toFloat(), canvas.height.toFloat(), paint)
    }

    private fun drawProductImage(canvas: Canvas, imagePath: String) {
        try {
            val file = File(imagePath)
            if (!file.exists()) return

            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            BitmapFactory.decodeFile(imagePath, options)

            val sampleSize = maxOf(
                options.outWidth / CARD_SIZE,
                options.outHeight / CARD_SIZE,
                1
            )
            options.apply {
                inSampleSize = sampleSize
                inJustDecodeBounds = false
            }

            val bitmap = BitmapFactory.decodeFile(imagePath, options) ?: return

            // Scale to fill card width, crop to top portion
            val scale = CARD_SIZE.toFloat() / bitmap.width
            val scaledHeight = (bitmap.height * scale).toInt()
            val scaled = Bitmap.createScaledBitmap(bitmap, CARD_SIZE, scaledHeight, true)
            bitmap.recycle()

            // Draw product image in top 65% of card
            val imageHeight = (CARD_SIZE * 0.65f).toInt()
            val srcRect = Rect(0, 0, scaled.width, minOf(scaled.height, imageHeight))
            val dstRect = Rect(0, 0, CARD_SIZE, imageHeight)

            val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
            canvas.drawBitmap(scaled, srcRect, dstRect, paint)
            scaled.recycle()
        } catch (e: Exception) {
            // If image fails, background gradient remains
        }
    }

    private fun drawGradientOverlay(canvas: Canvas, templateId: String) {
        val colors = getTemplateColors(templateId)
        // Bottom gradient for text readability
        val gradientPaint = Paint().apply {
            shader = LinearGradient(
                0f, CARD_SIZE * 0.4f, 0f, CARD_SIZE.toFloat(),
                Color.TRANSPARENT, Color.argb(230, 
                    Color.red(colors.first), 
                    Color.green(colors.first), 
                    Color.blue(colors.first)),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, CARD_SIZE * 0.4f, CARD_SIZE.toFloat(), CARD_SIZE.toFloat(), gradientPaint)

        // Subtle top gradient
        val topGradient = Paint().apply {
            shader = LinearGradient(
                0f, 0f, 0f, CARD_SIZE * 0.15f,
                Color.argb(100, 0, 0, 0), Color.TRANSPARENT,
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, CARD_SIZE.toFloat(), CARD_SIZE * 0.15f, topGradient)
    }

    private fun drawBenefitText(canvas: Canvas, text: String, fontScale: Float, posY: Float) {
        if (text.isBlank()) return

        val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 36f * fontScale
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            setShadowLayer(4f, 2f, 2f, Color.argb(128, 0, 0, 0))
        }

        val textWidth = CARD_SIZE - (PADDING * 2)
        val startY = (CARD_SIZE * posY).toInt()
        val maxHeight = (CARD_SIZE * 0.25f).toInt()

        val staticLayout = StaticLayout.Builder
            .obtain(text, 0, text.length, textPaint, textWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(8f, 1.1f)
            .setMaxLines(5)
            .setIncludePad(true)
            .build()

        canvas.save()
        canvas.translate(PADDING.toFloat(), startY.toFloat())
        staticLayout.draw(canvas)
        canvas.restore()
    }

    private fun drawArtisanInfo(canvas: Canvas, name: String, phone: String) {
        val y = CARD_SIZE - PADDING - 20f

        // Phone number
        val phonePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(220, 255, 255, 255)
            textSize = 28f
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        }
        canvas.drawText("📞 $phone", PADDING.toFloat(), y, phonePaint)

        // Artisan name
        val namePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 30f
            typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
            setShadowLayer(3f, 1f, 1f, Color.argb(128, 0, 0, 0))
        }
        canvas.drawText("🎨 $name", PADDING.toFloat(), y - 40f, namePaint)
    }

    private fun drawBranding(canvas: Canvas, templateId: String) {
        val brandPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(150, 255, 255, 255)
            textSize = 20f
            typeface = Typeface.create("sans-serif-light", Typeface.ITALIC)
            textAlign = Paint.Align.RIGHT
        }
        canvas.drawText("Kumbara-Kala", (CARD_SIZE - PADDING).toFloat(), (CARD_SIZE - PADDING + 5).toFloat(), brandPaint)
    }

    private fun getTemplateColors(templateId: String): Pair<Int, Int> {
        return when (templateId) {
            "elegant" -> Pair(Color.parseColor("#2C1810"), Color.parseColor("#4A2C20"))
            "rustic" -> Pair(Color.parseColor("#5D3A1A"), Color.parseColor("#8B5E3C"))
            "modern" -> Pair(Color.parseColor("#1A1A2E"), Color.parseColor("#16213E"))
            "heritage" -> Pair(Color.parseColor("#6B3A2A"), Color.parseColor("#C67B4B"))
            else -> Pair(Color.parseColor("#3E2723"), Color.parseColor("#795548")) // default terracotta
        }
    }
}

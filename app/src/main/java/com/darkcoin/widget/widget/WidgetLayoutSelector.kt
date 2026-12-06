package com.darkcoin.widget.widget

/** Bounds are dp, including the XML padding and 48dp controls, with extra room for large fonts. */
object WidgetLayoutSelector {
    enum class Layout { DASHBOARD, STRIP, TALL, COMPACT, SHORT, SCAN_ONLY }
    data class Spec(val layout: Layout, val width: Int, val height: Int)

    private fun widthScale(fontScale: Float) = fontScale.coerceIn(1f, 1.3f)
    private fun heightScale(fontScale: Float) = fontScale.coerceAtLeast(1f)

    fun compactHeight(fontScale: Float) = (120 * heightScale(fontScale)).toInt()
    fun dashboardHeight(fontScale: Float) = (165 * heightScale(fontScale)).toInt()
    fun tallHeight(fontScale: Float) = (230 * heightScale(fontScale)).toInt()

    fun sizes(fontScale: Float): List<Spec> {
        val ws = widthScale(fontScale)
        val hs = heightScale(fontScale)
        return listOf(
            Spec(Layout.SCAN_ONLY, 64, 64),
            Spec(Layout.SHORT, 140, 64),
            Spec(Layout.COMPACT, 130, compactHeight(fontScale)),
            Spec(Layout.TALL, 130, tallHeight(fontScale)),
            Spec(Layout.STRIP, (240 * ws).toInt(), 56),
            Spec(Layout.DASHBOARD, (255 * ws).toInt(), dashboardHeight(fontScale)),
            // Only switch a wide widget to TALL when height grows well beyond a standard dashboard.
            Spec(Layout.TALL, (280 * ws).toInt(), (340 * hs).toInt())
        )
    }

    // RemoteViews(Map) also chooses the fitting layout with the largest area.
    fun select(width: Int, height: Int, fontScale: Float = 1f): Layout = sizes(fontScale)
        .filter { it.width <= width && it.height <= height }
        .maxByOrNull { it.width * it.height }?.layout ?: Layout.SCAN_ONLY
}

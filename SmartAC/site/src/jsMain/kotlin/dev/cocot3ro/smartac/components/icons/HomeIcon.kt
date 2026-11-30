package dev.cocot3ro.smartac.components.icons

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.dom.svg.Path
import com.varabyte.kobweb.compose.dom.svg.SVGSvgAttrsScope
import com.varabyte.kobweb.compose.dom.svg.Svg
import com.varabyte.kobweb.compose.ui.graphics.Color
import org.jetbrains.compose.web.css.px

@Composable
@Suppress("ModifierRequired")
fun HomeIcon(attrs: (SVGSvgAttrsScope.() -> Unit)? = null) {
    Svg(attrs = {
        width(24.px)
        height(24.px)
        viewBox(x = 0, y = 0, width = 24, height = 24)
        fill(Color.rgb(0xe3e3e3))
        attrs?.invoke(this)
    }) {
        Path {
            d("M6,19H9V13h6v6h3V10L12,5.5L6,10v9ZM4,21V9l8-6l8,6V21H13V15H11v6H4Zm8-8.75Z")
        }
    }
}

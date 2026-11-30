package dev.cocot3ro.smartac.components.icons

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.dom.svg.Path
import com.varabyte.kobweb.compose.dom.svg.SVGSvgAttrsScope
import com.varabyte.kobweb.compose.dom.svg.Svg
import com.varabyte.kobweb.compose.ui.graphics.Color
import org.jetbrains.compose.web.css.px

@Composable
@Suppress("ModifierRequired")
fun MemoryIcon(attrs: (SVGSvgAttrsScope.() -> Unit)? = null) {
    Svg(attrs = {
        width(24.px)
        height(24.px)
        viewBox(x = 0, y = 0, width = 24, height = 24)
        fill(Color.rgb(0xe3e3e3))
        attrs?.invoke(this)
    }) {
        Path {
            d("M9,15V9h6v6H9Zm2-2h2V11H11v2ZM9,21V19H7q-0.82,0-1.41-0.59T5,17V15H3V13H5V11H3V9H5V7Q5,6.18 5.59,5.59T7,5H9V3h2V5h2V3h2V5h2q0.82,0 1.41,0.59Q19,6.18 19,7V9h2v2H19v2h2v2H19v2q0,0.82-0.59,1.41T17,19H15v2H13V19H11v2H9Zm8-4V7H7V17H17Zm-5-5Z")
        }
    }
}

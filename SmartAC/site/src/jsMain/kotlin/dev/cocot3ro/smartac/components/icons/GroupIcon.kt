package dev.cocot3ro.smartac.components.icons

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.dom.svg.Path
import com.varabyte.kobweb.compose.dom.svg.SVGSvgAttrsScope
import com.varabyte.kobweb.compose.dom.svg.Svg
import com.varabyte.kobweb.compose.ui.graphics.Color
import org.jetbrains.compose.web.css.px

@Composable
@Suppress("ModifierRequired")
fun GroupIcon(attrs: (SVGSvgAttrsScope.() -> Unit)? = null) {
    Svg(attrs = {
        width(24.px)
        height(24.px)
        viewBox(x = 0, y = 0, width = 24, height = 24)
        fill(Color.rgb(0xe3e3e3))
        attrs?.invoke(this)
    }) {
        Path {
            d("M1,20V17.2q0-0.85 0.44-1.56q0.44-0.71 1.16-1.09q1.55-0.78 3.15-1.16T9,13t3.25,0.39t3.15,1.16q0.72,0.38 1.16,1.09T17,17.2V20H1Zm18,0V17q0-1.1-0.61-2.11q-0.61-1.01-1.74-1.74q1.27,0.15 2.4,0.51q1.13,0.36 2.1,0.89q0.9,0.5 1.38,1.11T23,17v3H19ZM6.18,10.83Q5,9.65 5,8T6.18,5.18T9,4t2.83,1.18T13,8t-1.17,2.82T9,12T6.18,10.83Zm11.65,0Q16.65,12 15,12q-0.27,0-0.7-0.06T13.6,11.8q0.67-0.8 1.04-1.78T15,8T14.64,5.97T13.6,4.2q0.35-0.13 0.7-0.16T15,4q1.65,0 2.82,1.18T19,8t-1.18,2.82ZM3,18H15V17.2q0-0.27-0.14-0.5q-0.14-0.22-0.36-0.35q-1.35-0.68-2.72-1.01T9,15T6.23,15.34T3.5,16.35Q3.28,16.48 3.14,16.7Q3,16.93 3,17.2V18Zm7.41-8.59Q11,8.82 11,8T10.41,6.59T9,6Q8.18,6 7.59,6.59Q7,7.18 7,8T7.59,9.41T9,10q0.83,0 1.41-0.59ZM9,18ZM9,8Z")
        }
    }
}

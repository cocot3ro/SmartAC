package dev.cocot3ro.smartac.components.sections

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.text.SpanText
import dev.cocot3ro.smartac.components.icons.GroupIcon
import dev.cocot3ro.smartac.components.icons.HomeIcon
import dev.cocot3ro.smartac.components.icons.LockIcon
import dev.cocot3ro.smartac.components.icons.MemoryIcon
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Header
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Ul

data class MenuItem(
    val icon: @Composable () -> Unit,
    val title: String,
    val href: String
)

val menuItems = arrayOf(
    MenuItem(
        icon = { HomeIcon() },
        title = "Dashboard", // TODO: Localize
        href = "/"
    ),
    MenuItem(
        icon = { MemoryIcon() },
        title = "Devices", // TODO: Localize
        href = "/devices"
    ),
    MenuItem(
        icon = { GroupIcon() },
        title = "Users", // TODO: Localize
        href = "/users"
    ),
    MenuItem(
        icon = { LockIcon() },
        title = "ACL",
        href = "/acl"
    )
)

@Composable
@Suppress("ModifierRequired")
fun SiteMenu() {
    val ctx: PageContext = rememberPageContext()

    Header(attrs = {
        classes("navbar-expand-md")
    }) {
        Div(attrs = {
            id("navbar-menu")
            classes("collapse", "navbar-collapse")
        }) {
            Div(attrs = {
                classes("navbar")
            }) {
                Div(attrs = {
                    classes("container-xl")
                }) {
                    Div(attrs = {
                        classes(
                            "row",
                            "flex-column",
                            "flex-md-row",
                            "flex-fill",
                            "align-items-center"
                        )
                    }) {
                        Div(attrs = {
                            classes("col")
                        }) {
                            Ul(attrs = {
                                classes("navbar-nav")
                            }) {
                                menuItems.forEach { menuItem ->
                                    Li(attrs = {
                                        classes("nav-item")
                                    }) {
                                        A(
                                            href = menuItem.href,
                                            attrs = {
                                                classes("nav-link")

                                                onClick { ev ->
                                                    ev.preventDefault()

                                                    ctx.router.tryRoutingTo(menuItem.href)
                                                }
                                            }
                                        ) {
                                            Span(attrs = {
                                                classes(
                                                    "nav-link-icon",
                                                    "d-md-none",
                                                    "d-lg-inline-block"
                                                )
                                            }) {
                                                menuItem.icon()
                                            }

                                            Span(attrs = {
                                                classes("nav-link-title")
                                            }) {
                                                SpanText(menuItem.title)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

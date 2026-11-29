import gg.modl.build.expandPluginDescriptor
import gg.modl.build.pluginDescriptorProperties

plugins {
    id("modl.minecraft-module")
}

modlJava {
    release = 25
}

dependencies {
    compileOnly(libs.paper.modern.api)
    compileOnly(project(":minecraft:platforms:spigot"))

    compileOnly(project(":minecraft:core"))
    compileOnly(project(":minecraft:server-features"))

    compileOnly(libs.polar.api)

    compileOnly(libs.lamp.common)
    compileOnly(libs.lamp.bukkit)
    compileOnly(libs.lamp.brigadier)
    compileOnly(libs.brigadier)
}

tasks.processResources {
    expandPluginDescriptor(pluginDescriptorProperties(), "paper-plugin.yml")
}

tasks.jar {
    manifest {
        attributes("Automatic-Module-Name" to "gg.modl.minecraft.platform.paper.plugin")
    }
}

import dev.kikugie.stonecutter.build.config.ReplacementContainer.RegexReplacementSpec
import dev.kikugie.stonecutter.build.config.ReplacementContainer.StringReplacementSpec

plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3" /* [SC] DO NOT EDIT */

stonecutter tasks {
    order("publishModrinth")
    order("publishCurseforge")
}

stonecutter parameters {
    replacements {
        string(current.parsed eq "1.8.9") {
            replace("ClientboundAnimatePacket", "EntityAnimationS2CPacket")
            replace("deathTime", "deathTicks")
            replace("hurtTime", "damagedTimer")
            replace("net.minecraft.client.multiplayer.ClientPacketListener", "net.minecraft.client.network.handler.ClientPlayNetworkHandler")
            replacePath("net.minecraft.network.protocol.game.ClientboundAnimatePacket", "net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket")
            replacePath("net.minecraft.world.damagesource.DamageSource", "net.minecraft.entity.damage.DamageSource")
            replacePath("net.minecraft.world.entity.Entity", "net.minecraft.entity.Entity")
            replacePath("net.minecraft.world.entity.LivingEntity", "net.minecraft.entity.living.LivingEntity")
            replacePath("net.minecraft.client.renderer.entity", "net.minecraft.client.render.entity")
            replacePath("net.minecraft.world.entity.boss.enderdragon.EnderDragon", "net.minecraft.entity.living.mob.monster.boss.EnderDragonEntity")
        }

        regex(current.parsed eq "1.8.9") {
            replaceWord("EnderDragon", "EnderDragonEntity")
        }
    }
}

private fun StringReplacementSpec.replacePath(from: String, to: String) {
    replace(from, to)
    replace(from.replace('.', '/'), to.replace('.', '/'))
}

private fun RegexReplacementSpec.replaceWord(from: String, to: String) {
    replace(
        "\\b${Regex.escape(from)}\\b", Regex.escapeReplacement(to),
        "\\b${Regex.escape(to)}\\b", Regex.escapeReplacement(from),
    )
}

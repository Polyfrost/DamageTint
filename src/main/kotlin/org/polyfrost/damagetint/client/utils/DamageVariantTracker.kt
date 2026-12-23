package org.polyfrost.damagetint.client.utils

//? if >1.8.9 {
import net.minecraft.tags.DamageTypeTags
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.damagesource.DamageTypes
//?}
import net.minecraft.world.entity.LivingEntity
//? if >1.8.9
import net.minecraft.world.entity.projectile.Projectile
//? if >1.8.9 && <1.21.4
//import net.minecraft.world.item.MaceItem

//? if =1.8.9 {
/*import net.minecraft.item.UseAction
import net.minecraft.world.entity.player.Player
*///?}

object DamageVariantTracker {
    private const val CRIT_WINDOW_TICKS = 1

    //? if >1.8.9 {
    @JvmStatic
    fun record(entity: LivingEntity, source: DamageSource) {
        entity.`damageTint$setVariant`(classify(source))
        entity.`damageTint$setHurtTick`(entity.tickCount)
    }
    //?} else {
    /*@JvmStatic
    fun record(entity: LivingEntity) {
        entity.`damageTint$setVariant`(if (isBlocking(entity)) DamageVariant.BLOCK else DamageVariant.OTHER)
        entity.`damageTint$setHurtTick`(entity.tickCount)
    }

    // isSwordBlocking reads itemInUse, which RemotePlayer only rebuilds once a tick and
    // so can be stale here; the synced flag is current but is never set for our own player.
    private fun isBlocking(entity: LivingEntity): Boolean {
        if (entity !is Player) {
            return false
        }

        if (entity.isSwordBlocking) {
            return true
        }

        val held = entity.inventory.selectedItem
        return entity.isUsingItem && held != null && held.useAction == UseAction.BLOCK
    }
    *///?}

    @JvmStatic
    fun recordCrit(entity: LivingEntity) {
        val variant = entity.`damageTint$getVariant`()
        if (variant == null || entity.tickCount - entity.`damageTint$getHurtTick`() > CRIT_WINDOW_TICKS) {
            return
        }

        if (entity.hurtTime > 0 && variant != DamageVariant.MACE && variant != DamageVariant.BLOCK) {
            entity.`damageTint$setVariant`(DamageVariant.CRIT)
        }
    }

    @JvmStatic
    fun get(entity: LivingEntity): DamageVariant = entity.`damageTint$getVariant`() ?: DamageVariant.OTHER

    //? if >1.8.9 {
    private fun classify(source: DamageSource): DamageVariant = when {
        //? if >=1.21.4 {
        source.`is`(DamageTypeTags.IS_MACE_SMASH) -> DamageVariant.MACE

        //?} else
        //isSmashAttack(source) -> DamageVariant.MACE

        source.`is`(DamageTypeTags.IS_PROJECTILE) -> DamageVariant.RANGED

        source.`is`(DamageTypeTags.IS_EXPLOSION) -> DamageVariant.EXPLOSION

        source.`is`(DamageTypes.MAGIC) ||
            source.`is`(DamageTypes.INDIRECT_MAGIC) ||
            source.`is`(DamageTypes.SONIC_BOOM) ||
            source.`is`(DamageTypes.DRAGON_BREATH) ||
            source.`is`(DamageTypes.WITHER) -> DamageVariant.MAGIC

        source.`is`(DamageTypeTags.IS_PLAYER_ATTACK) ||
            source.`is`(DamageTypes.MOB_ATTACK) ||
            source.`is`(DamageTypes.MOB_ATTACK_NO_AGGRO) -> DamageVariant.MELEE

        else -> classifyByEntity(source)
    }

    private fun classifyByEntity(source: DamageSource): DamageVariant {
        val direct = source.directEntity
        return when {
            direct is Projectile -> DamageVariant.RANGED
            direct is LivingEntity && direct === source.entity -> DamageVariant.MELEE
            else -> DamageVariant.OTHER
        }
    }
    //?}

    //? if >1.8.9 && <1.21.4 {
    /*private fun isSmashAttack(source: DamageSource): Boolean {
        val attacker = source.entity
        return attacker is LivingEntity && attacker.weaponItem.item is MaceItem && MaceItem.canSmashAttack(attacker)
    }
    *///?}
}

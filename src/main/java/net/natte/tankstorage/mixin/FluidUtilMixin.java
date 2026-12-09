package net.natte.tankstorage.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.natte.tankstorage.storage.TankFluidHandler;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FluidUtil.class)
public abstract class FluidUtilMixin {
    @WrapWithCondition(method = "lambda$tryFillContainer$1", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/fluids/capability/IFluidHandlerItem;fill(Lnet/neoforged/neoforge/fluids/FluidStack;Lnet/neoforged/neoforge/fluids/capability/IFluidHandler$FluidAction;)I"))
    private static boolean mixinName(IFluidHandlerItem fluidHandlerItem, FluidStack resource, IFluidHandler.FluidAction action) {
        if (fluidHandlerItem instanceof TankFluidHandler)
            return false;
        return true;
    }
}

package troy.autofish.gui;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import troy.autofish.FabricModAutofish;
import troy.autofish.config.Config;

import java.util.function.Function;

public class AutofishScreenBuilder {

    private static final Function<Boolean, Text> yesNoTextSupplier = Silian_bool -> {
        if (Silian_bool) return Text.translatable("options.autofish.toggle.on");
        else return Text.translatable("options.autofish.toggle.off");
    };

    public static Screen buildScreen(FabricModAutofish Silian_modAutofish, Screen Silian_parentScreen) {

        Config Silian_defaults = new Config();
        Config Silian_config = Silian_modAutofish.getConfig();

        ConfigBuilder Silian_builder = ConfigBuilder.create()
                .setParentScreen(Silian_parentScreen)
                .setTitle(Text.translatable("options.autofish.title"))
                .transparentBackground()
                .setDoesConfirmSave(true)
                .setSavingRunnable(() -> {
                    Silian_modAutofish.getConfig().enforceConstraints();
                    Silian_modAutofish.getConfigManager().writeConfig(true);
                });

        ConfigEntryBuilder Silian_entryBuilder = Silian_builder.entryBuilder();
        ConfigCategory Silian_configCat = Silian_builder.getOrCreateCategory(Text.translatable("options.autofish.config"));


        //Enable Autofish
        AbstractConfigListEntry Silian_toggleAutofish = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.enable.title"), Silian_config.isAutofishEnabled())
                .setDefaultValue(Silian_defaults.isAutofishEnabled())
                .setTooltip(Text.translatable("options.autofish.enable.tooltip"))
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setAutofishEnabled(Silian_newValue);
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();

        //Enable MultiRod
        AbstractConfigListEntry Silian_toggleMultiRod = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.multirod.title"), Silian_config.isMultiRod())
                .setDefaultValue(Silian_defaults.isMultiRod())
                .setTooltip(
                        Text.translatable("options.autofish.multirod.tooltip_0"),
                        Text.translatable("options.autofish.multirod.tooltip_1"),
                        Text.translatable("options.autofish.multirod.tooltip_2")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setMultiRod(Silian_newValue);
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();

        //Enable Break Protection
        AbstractConfigListEntry Silian_toggleBreakProtection = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.break_protection.title"), Silian_config.isNoBreak())
                .setDefaultValue(Silian_defaults.isNoBreak())
                .setTooltip(
                        Text.translatable("options.autofish.break_protection.tooltip_0"),
                        Text.translatable("options.autofish.break_protection.tooltip_1")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setNoBreak(Silian_newValue);
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();

        //Enable Persistent Mode
        AbstractConfigListEntry Silian_togglePersistentMode = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.persistent.title"), Silian_config.isPersistentMode())
                .setDefaultValue(Silian_defaults.isPersistentMode())
                .setTooltip(
                        Text.translatable("options.autofish.persistent.tooltip_0"),
                        Text.translatable("options.autofish.persistent.tooltip_1"),
                        Text.translatable("options.autofish.persistent.tooltip_2"),
                        Text.translatable("options.autofish.persistent.tooltip_3"),
                        Text.translatable("options.autofish.persistent.tooltip_4"),
                        Text.translatable("options.autofish.persistent.tooltip_5")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setPersistentMode(Silian_newValue);
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();


        //Enable Sound Detection
        AbstractConfigListEntry Silian_toggleSoundDetection = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.sound.title"), Silian_config.isUseSoundDetection())
                .setDefaultValue(Silian_defaults.isUseSoundDetection())
                .setTooltip(
                        Text.translatable("options.autofish.sound.tooltip_0"),
                        Text.translatable("options.autofish.sound.tooltip_1"),
                        Text.translatable("options.autofish.sound.tooltip_2"),
                        Text.translatable("options.autofish.sound.tooltip_3"),
                        Text.translatable("options.autofish.sound.tooltip_4"),
                        Text.translatable("options.autofish.sound.tooltip_5"),
                        Text.translatable("options.autofish.sound.tooltip_6"),
                        Text.translatable("options.autofish.sound.tooltip_7"),
                        Text.translatable("options.autofish.sound.tooltip_8"),
                        Text.translatable("options.autofish.sound.tooltip_9")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setUseSoundDetection(Silian_newValue);
                    Silian_modAutofish.getAutofish().setDetection();
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();

        //Enable Force MP Detection
        AbstractConfigListEntry Silian_toggleForceMPDetection = Silian_entryBuilder.startBooleanToggle(Text.translatable("options.autofish.multiplayer_compat.title"), Silian_config.isForceMPDetection())
                .setDefaultValue(Silian_defaults.isPersistentMode())
                .setTooltip(
                        Text.translatable("options.autofish.multiplayer_compat.tooltip_0"),
                        Text.translatable("options.autofish.multiplayer_compat.tooltip_1"),
                        Text.translatable("options.autofish.multiplayer_compat.tooltip_2")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setForceMPDetection(Silian_newValue);
                })
                .setYesNoTextSupplier(yesNoTextSupplier)
                .build();

        //Recast Delay
        AbstractConfigListEntry Silian_recastDelaySlider = Silian_entryBuilder.startLongSlider(Text.translatable("options.autofish.recast_delay.title"), Silian_config.getRecastDelay(), 500, 5000)
                .setDefaultValue(Silian_defaults.getRecastDelay())
                .setTooltip(
                        Text.translatable("options.autofish.recast_delay.tooltip_0"),
                        Text.translatable("options.autofish.recast_delay.tooltip_1")
                )
                .setTextGetter(Silian_value -> Text.translatable("options.autofish.recast_delay.value", Silian_value))
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setRecastDelay(Silian_newValue);
                })
                .build();

        //ClearLag Regex
        AbstractConfigListEntry Silian_clearLagRegexField = Silian_entryBuilder.startTextField(Text.translatable("options.autofish.clear_regex.title"), Silian_config.getClearLagRegex())
                .setDefaultValue(Silian_defaults.getClearLagRegex())
                .setTooltip(
                        Text.translatable("options.autofish.clear_regex.tooltip_0"),
                        Text.translatable("options.autofish.clear_regex.tooltip_1"),
                        Text.translatable("options.autofish.clear_regex.tooltip_2")
                )
                .setSaveConsumer(Silian_newValue -> {
                    Silian_modAutofish.getConfig().setClearLagRegex(Silian_newValue);
                })
                .build();


        SubCategoryBuilder Silian_subCatBuilderBasic = Silian_entryBuilder.startSubCategory(Text.translatable("options.autofish.basic.title"));
        Silian_subCatBuilderBasic.add(Silian_toggleAutofish);
        Silian_subCatBuilderBasic.add(Silian_toggleMultiRod);
        Silian_subCatBuilderBasic.add(Silian_toggleBreakProtection);
        Silian_subCatBuilderBasic.add((Silian_togglePersistentMode));
        Silian_subCatBuilderBasic.setExpanded(true);

        SubCategoryBuilder Silian_subCatBuilderAdvanced = Silian_entryBuilder.startSubCategory(Text.translatable("options.autofish.advanced.title"));
        Silian_subCatBuilderAdvanced.add(Silian_toggleSoundDetection);
        Silian_subCatBuilderAdvanced.add(Silian_toggleForceMPDetection);
        Silian_subCatBuilderAdvanced.add(Silian_recastDelaySlider);
        Silian_subCatBuilderAdvanced.add(Silian_clearLagRegexField);
        Silian_subCatBuilderAdvanced.setExpanded(true);

        Silian_configCat.addEntry(Silian_subCatBuilderBasic.build());
        Silian_configCat.addEntry(Silian_subCatBuilderAdvanced.build());

        return Silian_builder.build();

    }
}

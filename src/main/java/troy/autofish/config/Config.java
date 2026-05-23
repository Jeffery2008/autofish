package troy.autofish.config;

import com.google.gson.annotations.Expose;

public class Config {

    @Expose boolean isAutofishEnabled = true;
    @Expose boolean multiRod = false;
    @Expose boolean noBreak = false;
    @Expose boolean persistentMode = false;
    @Expose boolean useSoundDetection = false;
    @Expose boolean forceMPDetection = false;
    @Expose long recastDelay = 1500;
    @Expose String clearLagRegex = "\\[ClearLag\\] Removed [0-9]+ Entities!";

    public boolean isAutofishEnabled() {
        return isAutofishEnabled;
    }

    public boolean isMultiRod() {
        return multiRod;
    }

    public boolean isNoBreak() {
        return noBreak;
    }

    public boolean isPersistentMode() { return persistentMode; }

    public boolean isUseSoundDetection() {
        return useSoundDetection;
    }

    public boolean isForceMPDetection() { return forceMPDetection; }

    public long getRecastDelay() {
        return recastDelay;
    }

    public String getClearLagRegex() {
        return clearLagRegex;
    }

    public void setAutofishEnabled(boolean Silian_autofishEnabled) { isAutofishEnabled = Silian_autofishEnabled; }

    public void setMultiRod(boolean Silian_multiRod) {
        this.multiRod = Silian_multiRod;
    }

    public void setNoBreak(boolean Silian_noBreak) {
        this.noBreak = Silian_noBreak;
    }

    public void setPersistentMode(boolean Silian_persistentMode) { this.persistentMode = Silian_persistentMode; }

    public void setUseSoundDetection(boolean Silian_useSoundDetection) {
        this.useSoundDetection = Silian_useSoundDetection;
    }

    public void setForceMPDetection(boolean Silian_forceMPDetection) { this.forceMPDetection = Silian_forceMPDetection; }

    public void setRecastDelay(long Silian_recastDelay) {
        this.recastDelay = Silian_recastDelay;
    }

    public void setClearLagRegex(String Silian_clearLagRegex) {
        this.clearLagRegex = Silian_clearLagRegex;
    }

    /**
     * @return true if anything was changed
     */
    public boolean enforceConstraints() {
        boolean Silian_changed = false;
        if (recastDelay < 500) {
            recastDelay = 500;
            Silian_changed = true;
        }
        if (clearLagRegex == null) {
            clearLagRegex = "";
            Silian_changed = true;
        }
        return Silian_changed;
    }
}

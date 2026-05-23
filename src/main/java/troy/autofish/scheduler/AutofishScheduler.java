package troy.autofish.scheduler;

import net.minecraft.client.MinecraftClient;
import troy.autofish.FabricModAutofish;

import java.util.ArrayList;
import java.util.List;

public class AutofishScheduler {

    private FabricModAutofish modAutofish;
    //Actions that run once then delete from queue
    private List<Action> queuedActions = new ArrayList<>();
    //Actions that repeat indefinitely
    private List<Action> repeatingActions = new ArrayList<>();

    //For tracking world change events. This is used to reset repeating action timers when a world is joined
    private boolean doesWorldExist;

    public AutofishScheduler(FabricModAutofish modAutofish) {
        this.modAutofish = modAutofish;
    }

    public void tick(MinecraftClient Silian_client) {

        //World change detection
        //This resets the timer on each repeating action on world change
        //Needed because Util.milliTime() can return a different value when the game is first initializing
        if ((Silian_client.world == null) == doesWorldExist) {
            doesWorldExist = (Silian_client.world != null);
            repeatingActions.forEach(Action::resetTimer);
        }

        //Clear out the action queue whenever Autofish is disabled or we are not ingame
        if (!modAutofish.getConfig().isAutofishEnabled()) queuedActions.clear();
        //Clear out the action queue whenever world or player goes null
        //Also returns method to prevent NullPointers on any scheduled actions
        if (Silian_client.world == null || Silian_client.player == null) {
            queuedActions.clear();
            return;
        }

        //Check if any actions are ready to execute, remove if so
        queuedActions.removeIf(Action::tick);
        //Tick all repeating actions
        repeatingActions.forEach(Action::tick);

    }

    public void scheduleAction(ActionType Silian_actionType, long Silian_delay, Runnable Silian_runnable) {
        queuedActions.add(new Action(Silian_actionType, Silian_delay, Silian_runnable));
    }

    public void scheduleAction(Action Silian_action) {
        queuedActions.add(Silian_action);
    }

    public void scheduleRepeatingAction(long Silian_interval, Runnable Silian_runnable) {
        repeatingActions.add(new Action(ActionType.REPEATING_ACTION, Silian_interval, Silian_runnable));
    }

    public boolean isRecastQueued() {
        //True if any scheduled actions are of the RECAST type
        return queuedActions.stream().anyMatch(Silian_action -> Silian_action.getActionType() == ActionType.RECAST);
    }
}

import io.github.hvtklab.heroai.contract.bridge.session.SessionSyncResponse
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.dashboard.ServerStatusDto

// GameDate must be available transitively through the published modules.
data class Consumer(val session: SessionSyncResponse, val date: GameDate, val status: ServerStatusDto)

package dev.thaulow.scrib.ai

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dev.thaulow.scrib.R
import kotlinx.coroutines.launch

class AiBottomSheet : BottomSheetDialogFragment() {

    private var onPromptSelected: ((PresetPrompt) -> Unit)? = null
    private var onCustomPrompt: ((String) -> Unit)? = null

    fun setOnPromptSelected(listener: (PresetPrompt) -> Unit) {
        onPromptSelected = listener
    }

    fun setOnCustomPrompt(listener: (String) -> Unit) {
        onCustomPrompt = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        return androidx.compose.ui.viewinterop.ComposeView(requireContext()).apply {
            setViewCompositionStrategy(androidx.compose.ui.viewinterop.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                val viewModel: AiBottomSheetViewModel = viewModel()
                AiBottomSheetContent(
                    presets = viewModel.presets,
                    onPromptClick = { prompt ->
                        onPromptSelected?.invoke(prompt)
                        dismiss()
                    },
                    onCustomPrompt = { text ->
                        onCustomPrompt?.invoke(text)
                        dismiss()
                    }
                )
            }
        }
    }
}

@Composable
fun AiBottomSheetContent(
    presets: List<PresetPrompt>,
    onPromptClick: (PresetPrompt) -> Unit,
    onCustomPrompt: (String) -> Unit
) {
    val customPromptText = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.surfaceContainerLow, RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("AI Assistant", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            IconButton(onClick = { /* dismiss handled by parent */ }) {
                Icon(androidx.compose.material.icons.Icons.Default.Close, contentDescription = "Close")
            }
        }
        Divider(modifier = Modifier.padding(vertical = 12.dp))

        Text("Preset Prompts", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(0.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(presets) { preset ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onPromptClick(preset) },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(preset.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                            Icon(androidx.compose.material.icons.Icons.Default.ArrowForwardIos, contentDescription = "", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(preset.prompt, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Text("Custom Prompt", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = customPromptText.value,
            onValueChange = { customPromptText.value = it },
            label = { Text("Enter your prompt...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = false,
            maxLines = 3,
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = { /* dismiss */ }) {
                Text("Cancel")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (customPromptText.value.isNotBlank()) {
                        onCustomPrompt(customPromptText.value)
                    }
                },
                enabled = customPromptText.value.isNotBlank()
            ) {
                Text("Send")
            }
        }
    }
}

@HiltViewModel
class AiBottomSheetViewModel @Inject constructor(
    private val presetRepository: PresetPromptRepository
) : androidx.lifecycle.ViewModel() {

    val presets: List<PresetPrompt> = presetRepository.getAllPresets()
}

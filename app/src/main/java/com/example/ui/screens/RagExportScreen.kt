package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.SampleData
import com.example.ui.MainViewModel

@Composable
fun RagExportScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    var selectedFileTab by remember { mutableStateOf(0) } // 0: /llms.txt, 1: /llms-full.txt, 2: /index.json

    val fileContent = when (selectedFileTab) {
        0 -> SampleData.generateLlmsTxt()
        1 -> SampleData.generateLlmsFullTxt()
        else -> SampleData.generateIndexJson()
    }

    val fileName = when (selectedFileTab) {
        0 -> "/llms.txt"
        1 -> "/llms-full.txt"
        else -> "/index.json"
    }

    val mimeType = when (selectedFileTab) {
        2 -> "application/json; charset=utf-8"
        else -> "text/plain; charset=utf-8"
    }

    val copyToClipboard = {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Chinguitti RAG Export", fileContent)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "تم نسخ محتوى $fileName بنجاح (UTF-8)!", Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag("rag_export_screen")
    ) {
        // Header Info
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.DataObject,
                        contentDescription = "RAG Index",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "خزانة بيانات الذكاء الاصطناعي (AI Agent & RAG Context)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "ملفات مهيكلة معتمدة بتشفر UTF-8 القياسي لتزويد نماذج الذكاء الاصطناعي بالنص الكامل والمكتبات والمعطيات المعرفية لشنقيط.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Content-Type: $mimeType",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // File Selector Tabs
        TabRow(
            selectedTabIndex = selectedFileTab,
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.fillMaxWidth()
        ) {
            Tab(
                selected = selectedFileTab == 0,
                onClick = { selectedFileTab = 0 },
                text = { Text("/llms.txt", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.Description, contentDescription = null) },
                modifier = Modifier.testTag("tab_llms_txt")
            )
            Tab(
                selected = selectedFileTab == 1,
                onClick = { selectedFileTab = 1 },
                text = { Text("/llms-full.txt", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.Code, contentDescription = null) },
                modifier = Modifier.testTag("tab_llms_full_txt")
            )
            Tab(
                selected = selectedFileTab == 2,
                onClick = { selectedFileTab = 2 },
                text = { Text("/index.json", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.DataObject, contentDescription = null) },
                modifier = Modifier.testTag("tab_index_json")
            )
        }

        // Action Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "المعاينة التفاعلية للنص ($fileName):",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )

            Row {
                Button(
                    onClick = copyToClipboard,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.testTag("copy_file_btn")
                ) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("نسخ النص (Copy UTF-8)")
                }
            }
        }

        // Code/Text Content Inspector Box
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .horizontalScroll(rememberScrollState())
            ) {
                Text(
                    text = fileContent,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 13.sp,
                        lineHeight = 20.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

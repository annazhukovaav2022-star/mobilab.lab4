package com.lab4.ui.screens.subjectDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lab4.R
import com.lab4.data.db.DatabaseStorage
import com.lab4.data.entity.SubjectEntity
import com.lab4.data.entity.SubjectLabEntity
import com.lab4.ui.theme.Lab4Theme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailsScreen(
    id: Int,
) {
    val context = LocalContext.current
    val db = DatabaseStorage.getDatabase(context)
    val coroutineScope = rememberCoroutineScope()

    var subject by remember { mutableStateOf<SubjectEntity?>(null) }
    var subjectLabs by remember { mutableStateOf<List<SubjectLabEntity>>(emptyList()) }

    LaunchedEffect(Unit) {
        subject = db.subjectsDao.getSubjectById(id)
        subjectLabs = db.subjectLabsDao.getSubjectLabsBySubjectId(id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(Color.White)
                    .padding(end = 10.dp, top = 10.dp, bottom = 10.dp),
                title = {
                    Text(
                        text = subject?.title ?: "",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier
                            .background(colorResource(id = R.color.pink))
                            .padding(10.dp)
                            .fillMaxWidth()
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFECEFF1))
        ) {
            LazyColumn {
                items(subjectLabs) { lab ->
                    LabDetails(
                        lab = lab,
                        onStatusChange = { updatedLab ->
                            coroutineScope.launch(Dispatchers.IO) {
                                db.subjectLabsDao.updateSubjectLab(updatedLab)
                            }
                        },
                        onCommentChange = { newComment ->
                            val updatedLab = lab.copy(comment = newComment)
                            coroutineScope.launch(Dispatchers.IO) {
                                db.subjectLabsDao.updateSubjectLab(updatedLab)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LabDetails(
    lab: SubjectLabEntity,
    onStatusChange: (SubjectLabEntity) -> Unit,
    onCommentChange: (String) -> Unit
) {
    var isCompleted by remember { mutableStateOf(lab.isCompleted) }
    var inProgress by remember { mutableStateOf(lab.inProgress) }
    var comment by remember { mutableStateOf(lab.comment ?: "") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp)
            .background(Color.White)
    ) {
        Text(
            text = lab.title,
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, top = 15.dp)
        )

        Text(
            text = lab.description,
            fontSize = 15.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, top = 10.dp)
        )

        Text(
            text = "Статус:",
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, top = 15.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            )
            {
                Checkbox(
                    checked = isCompleted,
                    onCheckedChange = { checked ->
                        isCompleted = checked
                        if (checked) inProgress = false
                        onStatusChange(lab.copy(isCompleted = isCompleted, inProgress = inProgress))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = colorResource(id = R.color.pink)
                    )
                )
                Text(
                    text = "Виконано",
                    fontSize = 15.sp
                )
            }

            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = inProgress,
                    onCheckedChange = { checked ->
                        inProgress = checked
                        if (checked) isCompleted = false
                        onStatusChange(lab.copy(isCompleted = isCompleted, inProgress = inProgress))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = colorResource(id = R.color.pink)
                    )
                )
                Text(
                    text = "В прогресі",
                    fontSize = 15.sp
                )
            }

            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = !isCompleted && !inProgress,
                    onCheckedChange = { checked ->
                        if (checked) {
                            isCompleted = false
                            inProgress = false
                            onStatusChange(lab.copy(isCompleted = isCompleted, inProgress = inProgress))
                        }
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = colorResource(id = R.color.pink)
                    )
                )
                Text(
                    text = "Не почато",
                    fontSize = 15.sp
                )
            }
        }

        Text(
            text = "Коментар:",
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, top = 10.dp)
        )

        TextField(
            value = comment,
            onValueChange = {
                comment = it
                onCommentChange(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 15.dp, end = 15.dp, top = 10.dp),
            colors = TextFieldDefaults.colors(focusedIndicatorColor = colorResource(id = R.color.pink), cursorColor = colorResource(id = R.color.pink)),
            placeholder = {
                Text(text = "Додайте коментар")
            }
        )
    }
    }

@Preview(showBackground = true)
@Composable
private fun SubjectDetailsScreenPreview() {
    Lab4Theme {
        SubjectDetailsScreen(1)
    }
}
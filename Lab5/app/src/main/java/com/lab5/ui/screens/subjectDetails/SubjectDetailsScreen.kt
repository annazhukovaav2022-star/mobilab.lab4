package com.lab5.ui.screens.subjectDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lab5.data.entity.SubjectLabEntity
import com.lab5.ui.theme.Lab5Theme
import com.lab5.R
import org.koin.androidx.compose.getViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailsScreen(
    viewModel: SubjectDetailsViewModel = getViewModel(),
    id: Int,
) {
    val subjectState by viewModel.subjectStateFlow.collectAsState()
    val subjectLabsState by viewModel.subjectLabsListStateFlow.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initData(id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(Color.White)
                    .padding(end = 10.dp, top = 10.dp, bottom = 10.dp),
                title = {
                    Text(
                        text = subjectState?.title ?: "",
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
                items(subjectLabsState) { lab ->
                    LabDetails(
                        lab = lab,
                        onStatusChange = { updatedLab ->
                            viewModel.updateSubjectLab(updatedLab)
                        },
                        onCommentChange = { newComment ->
                            viewModel.updateSubjectLab(lab.copy(comment = newComment))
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
            Row {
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
                    fontSize = 15.sp,
                    modifier = Modifier
                        .padding(top = 13.dp)
                )
            }

            Row {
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
                    fontSize = 15.sp,
                    modifier = Modifier
                        .padding(top = 13.dp)
                )
            }

            Row {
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
                    fontSize = 15.sp,
                    modifier = Modifier
                        .padding(top = 13.dp)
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
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = colorResource(id = R.color.pink),
                cursorColor = colorResource(id = R.color.pink)
            ),
            placeholder = { Text(text = "Додайте коментар") }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SubjectDetailsScreenPreview() {
    Lab5Theme {
        SubjectDetailsScreen(id = 1)
    }
}
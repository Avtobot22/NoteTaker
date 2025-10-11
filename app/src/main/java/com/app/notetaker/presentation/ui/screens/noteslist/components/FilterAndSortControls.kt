package com.app.notetaker.presentation.ui.screens.noteslist.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.app.notetaker.R
import com.app.notetaker.presentation.ui.components.IconImage

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun FilterAndSortPanel(
    modifier: Modifier = Modifier,
    allTags: List<String>,
    selectedTags: Set<String>,
    onTagSelected: (String) -> Unit,
    sortCriteria: SortCriteria,
    onSortChanged: (SortCriteria) -> Unit,
    onClearFilters: () -> Unit
) {
    var filtersVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { filtersVisible = !filtersVisible }
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            IconImage(
                icon = Icons.Default.FilterList,
                contentDescription = stringResource(R.string.show_filters),
                tint = MaterialTheme.colorScheme.onBackground
            )
            Text(
                stringResource(R.string.show_filters_and_sort),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        AnimatedVisibility(visible = filtersVisible) {
            Column(modifier = Modifier.padding(horizontal = 10.dp)) {
                SortDropdown(
                    currentSort = sortCriteria,
                    onSortChanged = onSortChanged,
                    modifier = Modifier.padding(bottom = 10.dp)
                )

                if (allTags.isNotEmpty()) {
                    Text(
                        stringResource(R.string.tags),
                        style = MaterialTheme.typography.titleMedium
                    )
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        allTags.forEach { tag ->
                            FilterChip(
                                selected = tag in selectedTags,
                                onClick = { onTagSelected(tag) },
                                label = { Text(tag) }
                            )
                        }
                    }
                }
                Button(
                    onClick = onClearFilters,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Text(stringResource(R.string.reset_filters))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SortDropdown(
    currentSort: SortCriteria,
    onSortChanged: (SortCriteria) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val sortOptions = mapOf(
        SortCriteria.DateDesc to stringResource(R.string.sort_date_desc),
        SortCriteria.DateAsc to stringResource(R.string.sort_date_asc),
        SortCriteria.TitleAsc to stringResource(R.string.sort_title_asc),
        SortCriteria.TitleDesc to stringResource(R.string.sort_title_desc)
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = sortOptions[currentSort] ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.sort)) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            sortOptions.forEach { (criteria, text) ->
                DropdownMenuItem(
                    text = { Text(text) },
                    onClick = {
                        onSortChanged(criteria)
                        expanded = false
                    }
                )
            }
        }
    }
}
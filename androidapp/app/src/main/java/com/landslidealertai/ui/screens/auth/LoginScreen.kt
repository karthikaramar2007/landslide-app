package com.landslidealertai.ui.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.domain.model.UserRole
import com.landslidealertai.ui.components.CleanCard
import com.landslidealertai.ui.components.FormFieldClean
import com.landslidealertai.ui.components.PrimaryButton
import com.landslidealertai.ui.theme.*
import com.landslidealertai.utils.AppLanguage
import com.landslidealertai.utils.LanguageManager

import com.landslidealertai.data.repository.LandslideRepository
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    repository: LandslideRepository,
    onLoginSuccess: (UserRole) -> Unit
) {
    val context = LocalContext.current
    val currentLang by LanguageManager.currentLanguage
    val configuration = LocalConfiguration.current
    val isWideScreen = configuration.screenWidthDp >= 600

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(UserRole.FIELD_OFFICER) }
    var showLangMenu by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        if (isWideScreen) {
            // Two-Panel Row Layout for Tablets / Wide Screens
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Brand / Info Pane
                Box(modifier = Modifier.weight(1f)) {
                    BrandInfoPane()
                }

                // Right Authentication Form Pane
                Box(modifier = Modifier.weight(1f)) {
                    LoginFormPane(
                        email = email,
                        onEmailChange = { email = it },
                        password = password,
                        onPasswordChange = { password = it },
                        selectedRole = selectedRole,
                        onRoleSelect = { selectedRole = it },
                        currentLang = currentLang,
                        showLangMenu = showLangMenu,
                        onToggleLangMenu = { showLangMenu = !showLangMenu },
                        onSelectLang = { lang ->
                            LanguageManager.setLanguage(context, lang)
                            showLangMenu = false
                        },
                        errorMessage = errorMessage,
                        isLoading = isLoading,
                        onLogin = {
                            if (email.isBlank()) {
                                errorMessage = "Please enter your User ID."
                                return@LoginFormPane
                            }
                            if (password.isBlank()) {
                                errorMessage = "Please enter your password."
                                return@LoginFormPane
                            }
                            isLoading = true
                            errorMessage = null
                            scope.launch {
                                val res = repository.login(email, password, selectedRole.name)
                                isLoading = false
                                if (res != null) {
                                    // Assuming res contains user details, navigate on success
                                    onLoginSuccess(selectedRole)
                                } else {
                                    errorMessage = "Invalid User ID or password."
                                }
                            }
                        }
                    )
                }
            }
        } else {
            // Stack Vertically for Phones / Compact Screens
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                BrandInfoPane()
                LoginFormPane(
                    email = email,
                    onEmailChange = { email = it },
                    password = password,
                    onPasswordChange = { password = it },
                    selectedRole = selectedRole,
                    onRoleSelect = { selectedRole = it },
                    currentLang = currentLang,
                    showLangMenu = showLangMenu,
                    onToggleLangMenu = { showLangMenu = !showLangMenu },
                    onSelectLang = { lang ->
                        LanguageManager.setLanguage(context, lang)
                        showLangMenu = false
                    },
                    errorMessage = errorMessage,
                    isLoading = isLoading,
                    onLogin = {
                        if (email.isBlank()) {
                            errorMessage = "Please enter your User ID."
                            return@LoginFormPane
                        }
                        if (password.isBlank()) {
                            errorMessage = "Please enter your password."
                            return@LoginFormPane
                        }
                        isLoading = true
                        errorMessage = null
                        scope.launch {
                            val res = repository.login(email, password, selectedRole.name)
                            isLoading = false
                            if (res != null) {
                                // Assuming res contains user details, navigate on success
                                onLoginSuccess(selectedRole)
                            } else {
                                errorMessage = "Invalid User ID or password."
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun BrandInfoPane() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = "Landslide Alert AI Logo",
            modifier = Modifier.size(96.dp)
        )
    }
}

@Composable
private fun LoginFormPane(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    selectedRole: UserRole,
    onRoleSelect: (UserRole) -> Unit,
    currentLang: AppLanguage,
    showLangMenu: Boolean,
    onToggleLangMenu: () -> Unit,
    onSelectLang: (AppLanguage) -> Unit,
    errorMessage: String?,
    isLoading: Boolean,
    onLogin: () -> Unit
) {
    CleanCard(elevation = 4.dp) {
        // Top Language Selector Dropdown Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.login_title),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = PrimaryText
            )

            Box {
                OutlinedButton(
                    onClick = onToggleLangMenu,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ForestGreen)
                ) {
                    Icon(Icons.Default.Language, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = currentLang.displayName,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ForestGreen
                    )
                }

                DropdownMenu(
                    expanded = showLangMenu,
                    onDismissRequest = onToggleLangMenu
                ) {
                    AppLanguage.entries.forEach { lang ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${lang.nativeName} (${lang.displayName})",
                                    fontWeight = if (lang == currentLang) FontWeight.Bold else FontWeight.Normal,
                                    color = if (lang == currentLang) ForestGreen else PrimaryText
                                )
                            },
                            onClick = { onSelectLang(lang) }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Role Selection Chips
        Text(
            text = stringResource(R.string.select_role),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = SecondaryText
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            FilterChip(
                selected = selectedRole == UserRole.FIELD_OFFICER,
                onClick = { onRoleSelect(UserRole.FIELD_OFFICER) },
                label = { Text(stringResource(R.string.role_field_officer), fontWeight = FontWeight.Bold) },
                modifier = Modifier.weight(1f).padding(end = 4.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = ForestGreen,
                    selectedLabelColor = AppSurface
                )
            )

            FilterChip(
                selected = selectedRole == UserRole.CITIZEN,
                onClick = { onRoleSelect(UserRole.CITIZEN) },
                label = { Text(stringResource(R.string.role_citizen), fontWeight = FontWeight.Bold) },
                modifier = Modifier.weight(1f).padding(start = 4.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = ForestGreen,
                    selectedLabelColor = AppSurface
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        FormFieldClean(
            value = email,
            onValueChange = onEmailChange,
            label = stringResource(R.string.email_or_user_id),
            leadingIcon = Icons.Default.Person
        )

        Spacer(modifier = Modifier.height(12.dp))

        FormFieldClean(
            value = password,
            onValueChange = onPasswordChange,
            label = stringResource(R.string.password),
            leadingIcon = Icons.Default.Lock
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            PrimaryButton(
                text = stringResource(R.string.login_button),
                onClick = onLogin
            )
        }
    }
}

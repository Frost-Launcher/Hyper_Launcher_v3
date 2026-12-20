
@Composable
private fun SidebarCardContent(
    modifier: Modifier = Modifier,
    hasBackground: Boolean,
    backgroundTransparency: Float,
    headScale: Float,
    headInteractionSource: MutableInteractionSource,
    currentAccount: Account?,
    skinHead: android.graphics.Bitmap?,
    instanceIcon: android.graphics.drawable.Drawable?,
    selectedInstance: DisplayInstance?,
    onAccountManagerClick: () -> Unit,
    onVersionSpinnerClick: () -> Unit,
    onEditProfileClick: (DisplayInstance?) -> Unit,
    onPlayClick: () -> Unit,
    showHead: Boolean = true
) {
    val iceBlue = Color(0xFF8BE9FF)
    val panelColor = Color(0xCC071B33)
    val textColor = Color(0xFFEAFBFF)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        color = panelColor,
        contentColor = textColor,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = (if (showHead) Modifier.fillMaxSize() else Modifier.fillMaxWidth())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (showHead) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .scale(headScale)
                            .clickable(
                                interactionSource = headInteractionSource,
                                indication = null,
                                onClick = onAccountManagerClick
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (currentAccount != null) {
                            if (skinHead != null) {
                                Image(
                                    bitmap = skinHead.asImageBitmap(),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Fit,
                                    filterQuality = FilterQuality.None
                                )
                            } else {
                                LoadingIndicator(
                                    modifier = Modifier.size(42.dp),
                                    color = iceBlue
                                )
                            }
                        } else {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = translatedText(
                                    stringResource(R.string.home_add_account)
                                ),
                                modifier = Modifier.size(32.dp),
                                tint = iceBlue
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = Color(0x5537BDEB),
                contentColor = textColor
            ) {
                Row(
                    modifier = Modifier.padding(
                        start = 12.dp,
                        end = 6.dp,
                        top = 6.dp,
                        bottom = 6.dp
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = onVersionSpinnerClick)
                            .padding(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (instanceIcon != null) {
                                Image(
                                    painter = rememberDrawablePainter(instanceIcon),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = iceBlue
                                )
                            }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            val name = selectedInstance?.name
                            val instanceDisplayName = if (selectedInstance == null) {
                                translatedText(stringResource(R.string.no_instance))
                            } else if (name.isNullOrBlank()) {
                                translatedText(stringResource(R.string.home_unnamed))
                            } else {
                                name
                            }

                            Text(
                                text = instanceDisplayName,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                fontSize = 11.sp,
                                color = textColor
                            )

                            Text(
                                text = selectedInstance?.versionId
                                    ?: translatedText(stringResource(R.string.version_select_hint)),
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp),
                                color = iceBlue
                            )
                        }
                    }

                    IconButton(
                        onClick = { onEditProfileClick(selectedInstance) },
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = translatedText(
                                stringResource(R.string.home_edit_profile)
                            ),
                            modifier = Modifier.size(24.dp),
                            tint = iceBlue
                        )
                    }
                }
            }

            MineButton(
                text = translatedText(stringResource(R.string.home_launch)),
                onClick = onPlayClick,
                modifier = Modifier.fillMaxWidth(),
                height = 56.dp
            )
        }
    }
}

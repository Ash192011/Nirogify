//package com.example.medikart_v1
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.DropdownMenuItem
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.ExposedDropdownMenuBox
//import androidx.compose.material3.ExposedDropdownMenuDefaults
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AyurRasoiScreen(onBack: () -> Unit) {
//    // --- Data Setup ---
//    val herbs = remember {
//        listOf(
//            Herb("Neem", " \n Medicinal Use:\n\n Neem is known for its anti-inflammatory, antibacterial, and antifungal properties. It is used to treat various skin conditions, boost the immune system, and improve digestion.\n\n Healthy Dish:\n\n Neem leaves can be used to make Neem Leaf Chutney by blending them with coconut, green chilies, and a dash of lemon juice. This chutney is rich in nutrients and can be served as a side dish.", "neem"),
//            Herb("Tulsi", " \n Medicinal Use: \n\n Tulsi, or Holy Basil, is revered for its immune-boosting, anti-inflammatory, and antimicrobial properties. It is often used to treat respiratory conditions and as a general health tonic. \n\n Healthy Dish:\n\n Tulsi Green Tea is a popular choice. You can infuse fresh tulsi leaves with green tea for a soothing and refreshing beverage that's rich in antioxidants.", "tulsi"),
//            Herb("Ashwagandha", "\n Medicinal Use: \n\n` Ashwagandha is an adaptogenic herb that helps reduce stress, improve stamina, and boost immunity. It's also known for its anti-inflammatory properties. \n\n Healthy Dish: \n\n You can make Ashwagandha Chai by adding ashwagandha root powder to your regular cup of tea. It can provide a calming effect and support overall well-being.", "ashwagandha"),
//            Herb("Giloy", "\n Medicinal Use:\n\n Giloy is considered an immunity booster and is used to treat various fevers, respiratory issues, and to improve overall health. \n\n Healthy Dish:\n\n Giloy Juice can be made by blending fresh giloy stems with water and a pinch of ginger. It's a bitter-tasting, but health-promoting drink.", "giloy"),
//            Herb("Amla", "\n Medicinal Use: \n\n Amla is one of the richest sources of vitamin C and is known for its antioxidant properties. It helps boost immunity, improve digestion, and promote hair and skin health. \n\n Healthy Dish: \n\n Amla Chutney can be made by blending fresh amla with green chilies, ginger, and some spices. It's a tangy and nutritious condiment.", "amla"),
//            Herb("Turmeric", "\n Medicinal Use: \n\n Turmeric is a potent anti-inflammatory and antioxidant herb. It is used to treat a wide range of ailments, including arthritis, digestive issues, and skin conditions. \n\n  Healthy Dish: \n\n Make Turmeric Golden Milk by combining turmeric powder with warm milk, a pinch of black pepper, and a touch of honey. It's a comforting and health-promoting drink.", "turmeric"),
//            Herb("Brahmi", "\n Medicinal Use: \n\n Brahmi is used to improve cognitive function, reduce stress and anxiety, and enhance memory. It's often used in Ayurvedic preparations for mental health. \n\n Healthy Dish: \n\n You can make \"Brahmi Ghee\" by infusing ghee with dried Brahmi leaves. Use this infused ghee in cooking or as a topping for dishes to reap its benefits.", "brahmi"),
//            Herb("Moringa", "\n Medicinal Use: \n\n Moringa is a nutritional powerhouse, rich in vitamins, minerals, and antioxidants. It is used to boost energy, improve digestion, and support overall health. \n\n Healthy Dish: \n\n \"Moringa Leaf Soup\" can be prepared by incorporating fresh or dried moringa leaves into a flavorful vegetable soup for a nutritious meal.", "moringa"),
//            Herb("Triphala", "\n Medicinal Use: \n\n Triphala is a combination of three fruits - Amalaki, Bibhitaki, and Haritaki. It is known for its digestive benefits, promoting regular bowel movements, and detoxifying the body. \n\n Healthy Dish: \n\n You can make \"Triphala Tea\" by steeping Triphala powder in hot water. It can be consumed before bedtime to aid digestion and promote a healthy gut.", "triphala"),
//            Herb("Guggul", "\n Medicinal Use: \n\n Guggul is used to lower cholesterol levels, reduce inflammation, and support weight management. It is often included in Ayurvedic remedies for joint health. \n\n Healthy Dish: \n\n \"Guggul Extract Capsules\" are commonly available as a supplement rather than a culinary ingredient. Consult a healthcare professional for appropriate dosage and use.", "guggul"),
//            Herb("Aloe Vera", "\n Medicinal Use: \n\n Aloe vera is known for its soothing and healing properties for the skin. It's used to treat burns, skin irritations, and promote overall skin health. \n\n Healthy Dish: \n\n \"Aloe Vera Smoothie\" can be made by blending fresh aloe vera gel with fruits like pineapple and cucumber for a refreshing and skin-nourishing beverage.", "aloevera"),
//            Herb("Cardamom", "\n Medicinal Use: \n\n Cardamom is known for its digestive benefits, relieving nausea, and freshening breath. It's also used to improve circulation and as a mood enhancer. \n\n Healthy Dish: \n\n \"Cardamom Rice\" can be prepared by adding cardamom pods to rice while cooking. It imparts a delightful aroma and flavor to the rice.", "cardamom"),
//            Herb("Fenugreek", "\n Medicinal Use: \n\n Fenugreek seeds are used to regulate blood sugar levels, improve digestion, and enhance lactation in nursing mothers. \n\n Healthy Dish: \n\n \"Methi Paratha\" can be prepared by incorporating fenugreek leaves (methi) into whole wheat flatbreads. It's a delicious and nutritious option.", "fenugreek")
//        )
//    }
//
//
//    var selectedHerb by remember { mutableStateOf<Herb?>(null) }
//    var isDropdownExpanded by remember { mutableStateOf(false) }
//    val context = LocalContext.current
//
//    // --- UI ---
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Ayur Rasoi", fontWeight = FontWeight.Bold) },
//                navigationIcon = {
//                    IconButton(onClick = onBack) {
//                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
//                    }
//                }
//            )
//        }
//    ) { paddingValues ->
//        Box(modifier = Modifier.fillMaxSize()) {
//
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(paddingValues)
//                    .padding(16.dp)
//                    .verticalScroll(rememberScrollState()),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                // Dropdown Menu
//                ExposedDropdownMenuBox(
//                    expanded = isDropdownExpanded,
//                    onExpandedChange = { isDropdownExpanded = it }
//                ) {
//                    OutlinedTextField(
//                        value = selectedHerb?.name ?: "Select an Herb",
//                        onValueChange = {},
//                        readOnly = true,
//                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDropdownExpanded) },
//                        modifier = Modifier.menuAnchor().fillMaxWidth()
//                    )
//                    ExposedDropdownMenu(
//                        expanded = isDropdownExpanded,
//                        onDismissRequest = { isDropdownExpanded = false }
//                    ) {
//                        herbs.forEach { herb ->
//                            DropdownMenuItem(
//                                text = { Text(herb.name) },
//                                onClick = {
//                                    selectedHerb = herb
//                                    isDropdownExpanded = false
//                                }
//                            )
//                        }
//                    }
//                }
//
//                Spacer(modifier = Modifier.height(24.dp))
//
//                // Display selected herb information
//                selectedHerb?.let { herb ->
//                    Text(
//                        text = herb.description,
//                        fontSize = 18.sp,
//                        color = Color.Black
//                    )
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    // Dynamically load the image
//                    val imageResId = context.resources.getIdentifier(herb.imageName, "drawable", context.packageName)
//                    if (imageResId != 0) {
//                        Image(
//                            painter = painterResource(id = imageResId),
//                            contentDescription = herb.name,
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(200.dp)
//                                .clip(RoundedCornerShape(12.dp)),
//                            contentScale = ContentScale.Crop
//                        )
//                    }
//                }
//            }
//        }
//    }
//}

package com.example.medikart_v1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── Design tokens ─────────────────────────────────────────────────
private val ARGreenPrimary  = Color(0xFF2E7D32)
private val ARGreenDark     = Color(0xFF1B5E20)
private val ARGreenLight    = Color(0xFF43A047)
private val ARAccentLime    = Color(0xFFAED581)
private val ARPageBg        = Brush.verticalGradient(listOf(Color(0xFFF1F8E9), Color(0xFFDCEDC8)))
private val ARHeaderGrad    = Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF2E7D32)))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AyurRasoiScreen(onBack: () -> Unit) {
    // --- Data Setup --- (unchanged)
    val herbs = remember {
        listOf(
            Herb("Neem", " \n Medicinal Use:\n\n Neem is known for its anti-inflammatory, antibacterial, and antifungal properties. It is used to treat various skin conditions, boost the immune system, and improve digestion.\n\n Healthy Dish:\n\n Neem leaves can be used to make Neem Leaf Chutney by blending them with coconut, green chilies, and a dash of lemon juice. This chutney is rich in nutrients and can be served as a side dish.", "neem"),
            Herb("Tulsi", " \n Medicinal Use: \n\n Tulsi, or Holy Basil, is revered for its immune-boosting, anti-inflammatory, and antimicrobial properties. It is often used to treat respiratory conditions and as a general health tonic. \n\n Healthy Dish:\n\n Tulsi Green Tea is a popular choice. You can infuse fresh tulsi leaves with green tea for a soothing and refreshing beverage that's rich in antioxidants.", "tulsi"),
            Herb("Ashwagandha", "\n Medicinal Use: \n\n` Ashwagandha is an adaptogenic herb that helps reduce stress, improve stamina, and boost immunity. It's also known for its anti-inflammatory properties. \n\n Healthy Dish: \n\n You can make Ashwagandha Chai by adding ashwagandha root powder to your regular cup of tea. It can provide a calming effect and support overall well-being.", "ashwagandha"),
            Herb("Giloy", "\n Medicinal Use:\n\n Giloy is considered an immunity booster and is used to treat various fevers, respiratory issues, and to improve overall health. \n\n Healthy Dish:\n\n Giloy Juice can be made by blending fresh giloy stems with water and a pinch of ginger. It's a bitter-tasting, but health-promoting drink.", "giloy"),
            Herb("Amla", "\n Medicinal Use: \n\n Amla is one of the richest sources of vitamin C and is known for its antioxidant properties. It helps boost immunity, improve digestion, and promote hair and skin health. \n\n Healthy Dish: \n\n Amla Chutney can be made by blending fresh amla with green chilies, ginger, and some spices. It's a tangy and nutritious condiment.", "amla"),
            Herb("Turmeric", "\n Medicinal Use: \n\n Turmeric is a potent anti-inflammatory and antioxidant herb. It is used to treat a wide range of ailments, including arthritis, digestive issues, and skin conditions. \n\n  Healthy Dish: \n\n Make Turmeric Golden Milk by combining turmeric powder with warm milk, a pinch of black pepper, and a touch of honey. It's a comforting and health-promoting drink.", "turmeric"),
            Herb("Brahmi", "\n Medicinal Use: \n\n Brahmi is used to improve cognitive function, reduce stress and anxiety, and enhance memory. It's often used in Ayurvedic preparations for mental health. \n\n Healthy Dish: \n\n You can make \"Brahmi Ghee\" by infusing ghee with dried Brahmi leaves. Use this infused ghee in cooking or as a topping for dishes to reap its benefits.", "brahmi"),
            Herb("Moringa", "\n Medicinal Use: \n\n Moringa is a nutritional powerhouse, rich in vitamins, minerals, and antioxidants. It is used to boost energy, improve digestion, and support overall health. \n\n Healthy Dish: \n\n \"Moringa Leaf Soup\" can be prepared by incorporating fresh or dried moringa leaves into a flavorful vegetable soup for a nutritious meal.", "moringa"),
            Herb("Triphala", "\n Medicinal Use: \n\n Triphala is a combination of three fruits - Amalaki, Bibhitaki, and Haritaki. It is known for its digestive benefits, promoting regular bowel movements, and detoxifying the body. \n\n Healthy Dish: \n\n You can make \"Triphala Tea\" by steeping Triphala powder in hot water. It can be consumed before bedtime to aid digestion and promote a healthy gut.", "triphala"),
            Herb("Guggul", "\n Medicinal Use: \n\n Guggul is used to lower cholesterol levels, reduce inflammation, and support weight management. It is often included in Ayurvedic remedies for joint health. \n\n Healthy Dish: \n\n \"Guggul Extract Capsules\" are commonly available as a supplement rather than a culinary ingredient. Consult a healthcare professional for appropriate dosage and use.", "guggul"),
            Herb("Aloe Vera", "\n Medicinal Use: \n\n Aloe vera is known for its soothing and healing properties for the skin. It's used to treat burns, skin irritations, and promote overall skin health. \n\n Healthy Dish: \n\n \"Aloe Vera Smoothie\" can be made by blending fresh aloe vera gel with fruits like pineapple and cucumber for a refreshing and skin-nourishing beverage.", "aloevera"),
            Herb("Cardamom", "\n Medicinal Use: \n\n Cardamom is known for its digestive benefits, relieving nausea, and freshening breath. It's also used to improve circulation and as a mood enhancer. \n\n Healthy Dish: \n\n \"Cardamom Rice\" can be prepared by adding cardamom pods to rice while cooking. It imparts a delightful aroma and flavor to the rice.", "cardamom"),
            Herb("Fenugreek", "\n Medicinal Use: \n\n Fenugreek seeds are used to regulate blood sugar levels, improve digestion, and enhance lactation in nursing mothers. \n\n Healthy Dish: \n\n \"Methi Paratha\" can be prepared by incorporating fenugreek leaves (methi) into whole wheat flatbreads. It's a delicious and nutritious option.", "fenugreek")
        )
    }

    var selectedHerb by remember { mutableStateOf<Herb?>(null) }
    var isDropdownExpanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // --- UI ---
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ARPageBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ── Header bar ────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ARHeaderGrad)
                    .padding(top = 36.dp, bottom = 20.dp, start = 8.dp, end = 22.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.size(12.dp))

                    Column {
                        Text(
                            text = "Ayur Rasoi",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Ancient herbs, modern wellness",
                            fontSize = 13.sp,
                            color = ARAccentLime,
                            fontWeight = FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Dropdown card ─────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(20.dp),
                        ambientColor = ARGreenPrimary.copy(alpha = 0.15f),
                        spotColor = ARGreenPrimary.copy(alpha = 0.15f)
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text = "Choose an Herb",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ARGreenDark
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    ExposedDropdownMenuBox(
                        expanded = isDropdownExpanded,
                        onExpandedChange = { isDropdownExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = selectedHerb?.name ?: "Select an Herb",
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDropdownExpanded) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ARGreenLight,
                                unfocusedBorderColor = ARGreenPrimary.copy(alpha = 0.4f),
                                focusedLabelColor = ARGreenLight,
                                unfocusedLabelColor = ARGreenPrimary.copy(alpha = 0.6f),
                                cursorColor = ARGreenLight
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = isDropdownExpanded,
                            onDismissRequest = { isDropdownExpanded = false }
                        ) {
                            herbs.forEach { herb ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = herb.name,
                                            fontSize = 15.sp,
                                            color = ARGreenDark
                                        )
                                    },
                                    onClick = {
                                        selectedHerb = herb
                                        isDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Herb detail card ──────────────────────────────────
            selectedHerb?.let { herb ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .shadow(
                            elevation = 4.dp,
                            shape = RoundedCornerShape(20.dp),
                            ambientColor = ARGreenPrimary.copy(alpha = 0.1f),
                            spotColor = ARGreenPrimary.copy(alpha = 0.1f)
                        )
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White)
                ) {
                    Column {
                        // Herb name header strip
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xFF1B5E20), Color(0xFF43A047))
                                    )
                                )
                                .padding(horizontal = 20.dp, vertical = 14.dp)
                        ) {
                            Text(
                                text = "✦  ${herb.name}",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        Column(modifier = Modifier.padding(20.dp)) {
                            // Dynamically load the image
                            val imageResId = context.resources.getIdentifier(
                                herb.imageName, "drawable", context.packageName
                            )
                            if (imageResId != 0) {
                                Image(
                                    painter = painterResource(id = imageResId),
                                    contentDescription = herb.name,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(14.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                            }

                            Text(
                                text = herb.description,
                                fontSize = 24.sp,
                                color = Color(0xFF1B2A1C),
//                                lineHeight = 22.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
package com.gonnmerino.ecommerce_eav.utils;

import com.gonnmerino.ecommerce_eav.models.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * Seeder de datos de prueba.
 *
 * Activar con: spring.profiles.active=dev
 *
 * Contraseñas (BCrypt):
 *   admin123  → $2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HE1W4RJBFTxZknpALkN6a
 *   password  → $2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi
 */
@Component
@Profile("dev")
public class seeder implements CommandLineRunner {

  @PersistenceContext
  private EntityManager em;

  @Override
  @Transactional
  public void run(String... args) {

    Long count = em.createQuery("SELECT COUNT(p) FROM Product p", Long.class).getSingleResult();
    if (count > 0) {
      System.out.println("[DataSeeder] Ya existen datos, omitiendo seed.");
      return;
    }
    System.out.println("[DataSeeder] Iniciando seed...");

    // ══════════════════════════════════════════════
    // ROLES  (prefijo ROLE_ requerido por Spring Security hasRole())
    // ══════════════════════════════════════════════
    Role roleAdmin  = role("ROLE_ADMIN");
    Role roleEditor = role("ROLE_EDITOR");
    Role roleUser   = role("ROLE_USER");

    // ══════════════════════════════════════════════
    // USUARIOS
    // ══════════════════════════════════════════════
    // BCrypt de "admin123"
    String HASH_ADMIN = "$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HE1W4RJBFTxZknpALkN6a";
    // BCrypt de "password"
    String HASH_USER  = "$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi";

    User admin   = user("Gonzalo Merino",   "admin@starshopping.com",    HASH_ADMIN, "Av. Corrientes 1234, CABA",      "+54 11 4444-0001", true,  roleAdmin);
    User editor  = user("Laura Gómez",      "editor@starshopping.com",   HASH_ADMIN, "Av. Santa Fe 987, CABA",         "+54 11 4444-0002", true,  roleEditor);
    User cliente1= user("Martín Rodríguez", "martin@gmail.com",          HASH_USER,  "Calle Falsa 123, Rosario",       "+54 341 555-1234", true,  roleUser);
    User cliente2= user("Sofía López",      "sofia@gmail.com",           HASH_USER,  "Belgrano 456, Córdoba",          "+54 351 555-5678", true,  roleUser);
    User inactivo= user("Carlos Pérez",     "carlos@gmail.com",          HASH_USER,  "San Martín 789, Mendoza",        "+54 261 555-9012", false, roleUser);

    // ══════════════════════════════════════════════
    // CATEGORÍAS
    // ══════════════════════════════════════════════
    Category catRopa        = cat("Ropa",        null);
    Category catCalzado     = cat("Calzado",     null);
    Category catElectronica = cat("Electrónica", null);
    Category catAutos       = cat("Autos",       null);
    Category catAccesorios  = cat("Accesorios",  null);

    Category catRemeras     = cat("Remeras",     catRopa);
    Category catPantalones  = cat("Pantalones",  catRopa);
    Category catZapatillas  = cat("Zapatillas",  catCalzado);
    Category catCelulares   = cat("Celulares",   catElectronica);
    Category catAudifonos   = cat("Audífonos",   catElectronica);
    Category catTeclados    = cat("Teclados",    catElectronica);
    Category catSedanes     = cat("Sedanes",     catAutos);
    Category catSUVs        = cat("SUVs",        catAutos);

    // ══════════════════════════════════════════════
    // ATRIBUTOS
    // ══════════════════════════════════════════════

    // Color
    Attribute attrColor = attr("Color", Attribute.ValueType.OPTIONAL, null, true);
    AttributeOption cNegro   = opt("Negro",       1, attrColor);
    AttributeOption cBlanco  = opt("Blanco",      2, attrColor);
    AttributeOption cGris    = opt("Gris",        3, attrColor);
    AttributeOption cAzul    = opt("Azul",        4, attrColor);
    AttributeOption cRojo    = opt("Rojo",        5, attrColor);
    AttributeOption cVerde   = opt("Verde",       6, attrColor);
    AttributeOption cRosado  = opt("Rosado",      7, attrColor);
    AttributeOption cPlata   = opt("Plateado",    8, attrColor);
    AttributeOption cDorado  = opt("Dorado",      9, attrColor);
    AttributeOption cMarron  = opt("Marrón",     10, attrColor);

    // Talle ropa
    Attribute attrTalleRopa = attr("Talle", Attribute.ValueType.OPTIONAL, null, true);
    AttributeOption tXS = opt("XS", 1, attrTalleRopa);
    AttributeOption tS  = opt("S",  2, attrTalleRopa);
    AttributeOption tM  = opt("M",  3, attrTalleRopa);
    AttributeOption tL  = opt("L",  4, attrTalleRopa);
    AttributeOption tXL = opt("XL", 5, attrTalleRopa);

    // Talle calzado
    Attribute attrNumero = attr("Número", Attribute.ValueType.DECIMAL, "AR", true);

    // Material
    Attribute attrMaterial = attr("Material", Attribute.ValueType.TEXT, null, false);

    // Almacenamiento
    Attribute attrStorage = attr("Almacenamiento", Attribute.ValueType.OPTIONAL, null, true);
    AttributeOption s128 = opt("128 GB", 1, attrStorage);
    AttributeOption s256 = opt("256 GB", 2, attrStorage);
    AttributeOption s512 = opt("512 GB", 3, attrStorage);

    // Conectividad
    Attribute attrConex = attr("Conectividad", Attribute.ValueType.OPTIONAL, null, false);
    AttributeOption conBT   = opt("Bluetooth",    1, attrConex);
    AttributeOption con35   = opt("Cable 3.5mm",  2, attrConex);
    AttributeOption conUSBC = opt("USB-C",        3, attrConex);

    // Switch (teclados)
    Attribute attrSwitch = attr("Switch", Attribute.ValueType.OPTIONAL, null, true);
    AttributeOption swBlue  = opt("Blue (clicky)",  1, attrSwitch);
    AttributeOption swBrown = opt("Brown (táctico)",2, attrSwitch);
    AttributeOption swRed   = opt("Red (lineal)",   3, attrSwitch);

    // Layout teclado
    Attribute attrLayout = attr("Layout", Attribute.ValueType.OPTIONAL, null, false);
    AttributeOption lay75   = opt("75%",  1, attrLayout);
    AttributeOption layTKL  = opt("TKL",  2, attrLayout);
    AttributeOption layFull = opt("Full",  3, attrLayout);

    // Transmisión (autos)
    Attribute attrTrans = attr("Transmisión", Attribute.ValueType.OPTIONAL, null, true);
    AttributeOption transAuto   = opt("Automática", 1, attrTrans);
    AttributeOption transManual = opt("Manual",     2, attrTrans);

    // Cilindrada (autos)
    Attribute attrCilindrada = attr("Cilindrada", Attribute.ValueType.DECIMAL, "cc", false);

    // ══════════════════════════════════════════════
    // CATEGORY ↔ ATTRIBUTE
    // ══════════════════════════════════════════════
    catAttr(catRemeras,    attrColor,      true);
    catAttr(catRemeras,    attrTalleRopa,  true);
    catAttr(catRemeras,    attrMaterial,   false);
    catAttr(catPantalones, attrColor,      true);
    catAttr(catPantalones, attrTalleRopa,  true);
    catAttr(catPantalones, attrMaterial,   false);
    catAttr(catZapatillas, attrColor,      true);
    catAttr(catZapatillas, attrNumero,     true);
    catAttr(catCelulares,  attrColor,      true);
    catAttr(catCelulares,  attrStorage,    true);
    catAttr(catAudifonos,  attrColor,      true);
    catAttr(catAudifonos,  attrConex,      true);
    catAttr(catTeclados,   attrColor,      true);
    catAttr(catTeclados,   attrSwitch,     true);
    catAttr(catTeclados,   attrLayout,     false);
    catAttr(catSedanes,    attrColor,      true);
    catAttr(catSedanes,    attrTrans,      true);
    catAttr(catSedanes,    attrCilindrada, false);
    catAttr(catSUVs,       attrColor,      true);
    catAttr(catSUVs,       attrTrans,      true);
    catAttr(catSUVs,       attrCilindrada, false);

    // ══════════════════════════════════════════════
    // PRODUCTOS
    // Imágenes: URLs reales de Unsplash temáticas por producto
    // ══════════════════════════════════════════════

    // ── 1. Remera Básica Algodón ──────────────────
    // Fotos: remeras blancas/negras sobre fondo limpio
    Product p1 = prod("Remera Básica Algodón", Product.PublicationStatus.PUBLISHED);
    addCat(p1, catRemeras);

    Image i1a = img("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400&q=80", "Remera blanca");
    Image i1b = img("https://images.unsplash.com/photo-1503341504253-dff4815485f1?w=400&q=80", "Remera negra");
    Image i1c = img("https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?w=400&q=80", "Remera gris");

    ProductVariant p1v1 = variant(p1,"Remera Básica - Blanco S","100% algodón peinado, regular fit.",new BigDecimal("4999"),"REM-BAS-WHT-S","rem-bas-wht-s",15);
    addOpt(p1v1,attrColor,cBlanco); addOpt(p1v1,attrTalleRopa,tS); addTxt(p1v1,attrMaterial,"Algodón 100%");
    addImg(p1, p1v1, i1a, 1);

    ProductVariant p1v2 = variant(p1,"Remera Básica - Blanco M","100% algodón peinado, regular fit.",new BigDecimal("4999"),"REM-BAS-WHT-M","rem-bas-wht-m",20);
    addOpt(p1v2,attrColor,cBlanco); addOpt(p1v2,attrTalleRopa,tM); addTxt(p1v2,attrMaterial,"Algodón 100%");
    addImg(p1, p1v2, i1a, 1);

    ProductVariant p1v3 = variant(p1,"Remera Básica - Negro L","100% algodón peinado, regular fit.",new BigDecimal("4999"),"REM-BAS-BLK-L","rem-bas-blk-l",12);
    addOpt(p1v3,attrColor,cNegro); addOpt(p1v3,attrTalleRopa,tL); addTxt(p1v3,attrMaterial,"Algodón 100%");
    addImg(p1, p1v3, i1b, 1);

    // ── 2. Remera Oversize Urbana ─────────────────
    Product p2 = prod("Remera Oversize Urbana", Product.PublicationStatus.PUBLISHED);
    addCat(p2, catRemeras);

    Image i2a = img("https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=400&q=80", "Oversize gris");
    Image i2b = img("https://images.unsplash.com/photo-1562157873-818bc0726f68?w=400&q=80", "Oversize negro");
    Image i2c = img("https://images.unsplash.com/photo-1618354691373-d851c5c3a990?w=400&q=80", "Oversize azul");

    ProductVariant p2v1 = variant(p2,"Oversize Urbana - Gris M","Corte oversized, caída holgada, streetwear.",new BigDecimal("7499"),"REM-OVR-GRY-M","rem-ovr-gry-m",8);
    addOpt(p2v1,attrColor,cGris); addOpt(p2v1,attrTalleRopa,tM); addTxt(p2v1,attrMaterial,"French Terry");
    addImg(p2, p2v1, i2a, 1);

    ProductVariant p2v2 = variant(p2,"Oversize Urbana - Negro L","Corte oversized, caída holgada, streetwear.",new BigDecimal("7499"),"REM-OVR-BLK-L","rem-ovr-blk-l",10);
    addOpt(p2v2,attrColor,cNegro); addOpt(p2v2,attrTalleRopa,tL); addTxt(p2v2,attrMaterial,"French Terry");
    addImg(p2, p2v2, i2b, 1);

    ProductVariant p2v3 = variant(p2,"Oversize Urbana - Azul XL","Corte oversized, caída holgada, streetwear.",new BigDecimal("7499"),"REM-OVR-BLU-XL","rem-ovr-blu-xl",5);
    addOpt(p2v3,attrColor,cAzul); addOpt(p2v3,attrTalleRopa,tXL); addTxt(p2v3,attrMaterial,"French Terry");
    addImg(p2, p2v3, i2c, 1);

    // ── 3. Pantalón Cargo Táctico ─────────────────
    Product p3 = prod("Pantalón Cargo Táctico", Product.PublicationStatus.PUBLISHED);
    addCat(p3, catPantalones);

    Image i3a = img("https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=400&q=80", "Cargo negro");
    Image i3b = img("https://images.unsplash.com/photo-1598522325074-042db73aa4e6?w=400&q=80", "Cargo verde");

    ProductVariant p3v1 = variant(p3,"Cargo Táctico - Negro S","Múltiples bolsillos, tela Ripstop.",new BigDecimal("18999"),"PAN-CAR-BLK-S","pan-car-blk-s",6);
    addOpt(p3v1,attrColor,cNegro); addOpt(p3v1,attrTalleRopa,tS); addTxt(p3v1,attrMaterial,"Ripstop 65/35");
    addImg(p3, p3v1, i3a, 1);

    ProductVariant p3v2 = variant(p3,"Cargo Táctico - Verde M","Múltiples bolsillos, tela Ripstop.",new BigDecimal("18999"),"PAN-CAR-GRN-M","pan-car-grn-m",4);
    addOpt(p3v2,attrColor,cVerde); addOpt(p3v2,attrTalleRopa,tM); addTxt(p3v2,attrMaterial,"Ripstop 65/35");
    addImg(p3, p3v2, i3b, 1);

    ProductVariant p3v3 = variant(p3,"Cargo Táctico - Gris L","Múltiples bolsillos, tela Ripstop.",new BigDecimal("18999"),"PAN-CAR-GRY-L","pan-car-gry-l",3);
    addOpt(p3v3,attrColor,cGris); addOpt(p3v3,attrTalleRopa,tL); addTxt(p3v3,attrMaterial,"Ripstop 65/35");
    addImg(p3, p3v3, i3a, 1);

    // ── 4. Zapatillas Running Pro ─────────────────
    // Fotos de zapatillas running
    Product p4 = prod("Zapatillas Running Pro", Product.PublicationStatus.PUBLISHED);
    addCat(p4, catZapatillas);

    Image i4a = img("https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400&q=80", "Running blancas");
    Image i4b = img("https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=400&q=80", "Running negras");

    ProductVariant p4v1 = variant(p4,"Running Pro - Blanco/Rojo 40","Suela EVA, amortiguación premium.",new BigDecimal("54999"),"ZAP-RUN-WHR-40","zap-run-whr-40",7);
    addOpt(p4v1,attrColor,cBlanco); addDec(p4v1,attrNumero,new BigDecimal("40"));
    addImg(p4, p4v1, i4a, 1);

    ProductVariant p4v2 = variant(p4,"Running Pro - Blanco/Rojo 42","Suela EVA, amortiguación premium.",new BigDecimal("54999"),"ZAP-RUN-WHR-42","zap-run-whr-42",5);
    addOpt(p4v2,attrColor,cBlanco); addDec(p4v2,attrNumero,new BigDecimal("42"));
    addImg(p4, p4v2, i4a, 1);

    ProductVariant p4v3 = variant(p4,"Running Pro - Negro 44","Suela EVA, amortiguación premium.",new BigDecimal("54999"),"ZAP-RUN-BLK-44","zap-run-blk-44",3);
    addOpt(p4v3,attrColor,cNegro); addDec(p4v3,attrNumero,new BigDecimal("44"));
    addImg(p4, p4v3, i4b, 1);

    // ── 5. Teclado Lofree Flow 2 ──────────────────
    // Fotos de teclados mecánicos estéticos
    Product p5 = prod("Teclado Lofree Flow 2", Product.PublicationStatus.PUBLISHED);
    addCat(p5, catTeclados);

    Image i5a = img("https://images.unsplash.com/photo-1618384887929-16ec33fab9ef?w=400&q=80", "Teclado blanco");
    Image i5b = img("https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=400&q=80", "Teclado negro");
    Image i5c = img("https://images.unsplash.com/photo-1541140532154-b024d705b90a?w=400&q=80", "Teclado detalle keycaps");

    ProductVariant p5v1 = variant(p5,"Flow 2 - Blanco / Red Switch","Gasket mount, POM plate, hot-swap. Wireless & USB-C.",new BigDecimal("159999"),"TEC-LF2-WHT-RED","tec-lf2-wht-red",6);
    addOpt(p5v1,attrColor,cBlanco); addOpt(p5v1,attrSwitch,swRed); addOpt(p5v1,attrLayout,lay75);
    addImg(p5, p5v1, i5a, 1); addImg(p5, p5v1, i5c, 2);

    ProductVariant p5v2 = variant(p5,"Flow 2 - Blanco / Brown Switch","Gasket mount, POM plate, hot-swap. Wireless & USB-C.",new BigDecimal("159999"),"TEC-LF2-WHT-BRN","tec-lf2-wht-brn",4);
    addOpt(p5v2,attrColor,cBlanco); addOpt(p5v2,attrSwitch,swBrown); addOpt(p5v2,attrLayout,lay75);
    addImg(p5, p5v2, i5a, 1);

    ProductVariant p5v3 = variant(p5,"Flow 2 - Negro / Red Switch","Gasket mount, POM plate, hot-swap. Wireless & USB-C.",new BigDecimal("159999"),"TEC-LF2-BLK-RED","tec-lf2-blk-red",5);
    addOpt(p5v3,attrColor,cNegro); addOpt(p5v3,attrSwitch,swRed); addOpt(p5v3,attrLayout,lay75);
    addImg(p5, p5v3, i5b, 1); addImg(p5, p5v3, i5c, 2);

    // ── 6. Toyota Corolla 2024 ────────────────────
    // Fotos de sedán blanco / gris / negro
    Product p6 = prod("Toyota Corolla 2024", Product.PublicationStatus.PUBLISHED);
    addCat(p6, catSedanes);

    Image i6a = img("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?w=400&q=80", "Corolla blanco exterior");
    Image i6b = img("https://images.unsplash.com/photo-1541899481282-d53bffe3c35d?w=400&q=80", "Corolla negro exterior");
    Image i6c = img("https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?w=400&q=80", "Interior sedan");

    ProductVariant p6v1 = variant(p6,"Corolla XEI - Blanco Perla CVT","2.0L Dual VVT-i, 170cv. Pantalla 9\". Cámara 360°.",new BigDecimal("33500000"),"TOY-COR-WHT-CVT","toy-cor-wht-cvt",3);
    addOpt(p6v1,attrColor,cBlanco); addOpt(p6v1,attrTrans,transAuto); addDec(p6v1,attrCilindrada,new BigDecimal("1987"));
    addImg(p6, p6v1, i6a, 1); addImg(p6, p6v1, i6c, 2);

    ProductVariant p6v2 = variant(p6,"Corolla XEI - Gris Oscuro CVT","2.0L Dual VVT-i, 170cv. Pantalla 9\". Cámara 360°.",new BigDecimal("33500000"),"TOY-COR-GRY-CVT","toy-cor-gry-cvt",2);
    addOpt(p6v2,attrColor,cGris); addOpt(p6v2,attrTrans,transAuto); addDec(p6v2,attrCilindrada,new BigDecimal("1987"));
    addImg(p6, p6v2, i6b, 1); addImg(p6, p6v2, i6c, 2);

    ProductVariant p6v3 = variant(p6,"Corolla SE - Blanco Manual","2.0L Dual VVT-i, 170cv. Versión entry con 6 velocidades.",new BigDecimal("29800000"),"TOY-COR-WHT-MAN","toy-cor-wht-man",1);
    addOpt(p6v3,attrColor,cBlanco); addOpt(p6v3,attrTrans,transManual); addDec(p6v3,attrCilindrada,new BigDecimal("1987"));
    addImg(p6, p6v3, i6a, 1);

    // ── 7. Toyota Hilux 2024 ──────────────────────
    Product p7 = prod("Toyota Hilux 2024", Product.PublicationStatus.PUBLISHED);
    addCat(p7, catSUVs);

    Image i7a = img("https://images.unsplash.com/photo-1503376780353-7e6692767b70?w=400&q=80", "Pickup blanca off-road");
    Image i7b = img("https://images.unsplash.com/photo-1519641471654-76ce0107ad1b?w=400&q=80", "Pickup negra");

    ProductVariant p7v1 = variant(p7,"Hilux SRX - Blanco 4x4 AT","2.8L Turbo Diesel 204cv, doble cabina, diferencial trasero.",new BigDecimal("58900000"),"TOY-HIL-WHT-4AT","toy-hil-wht-4at",2);
    addOpt(p7v1,attrColor,cBlanco); addOpt(p7v1,attrTrans,transAuto); addDec(p7v1,attrCilindrada,new BigDecimal("2755"));
    addImg(p7, p7v1, i7a, 1);

    ProductVariant p7v2 = variant(p7,"Hilux SRV - Negro 4x4 AT","2.8L Turbo Diesel 204cv, doble cabina, pantalla 8\".",new BigDecimal("55500000"),"TOY-HIL-BLK-4AT","toy-hil-blk-4at",3);
    addOpt(p7v2,attrColor,cNegro); addOpt(p7v2,attrTrans,transAuto); addDec(p7v2,attrCilindrada,new BigDecimal("2755"));
    addImg(p7, p7v2, i7b, 1);

    ProductVariant p7v3 = variant(p7,"Hilux DX - Blanco 4x2 MT","2.4L Turbo Diesel 150cv, cabina simple, versión trabajo.",new BigDecimal("38200000"),"TOY-HIL-WHT-2MT","toy-hil-wht-2mt",5);
    addOpt(p7v3,attrColor,cBlanco); addOpt(p7v3,attrTrans,transManual); addDec(p7v3,attrCilindrada,new BigDecimal("2393"));
    addImg(p7, p7v3, i7a, 1);

    // ── 8. Smartphone StarX Alpha ─────────────────
    Product p8 = prod("Smartphone StarX Alpha", Product.PublicationStatus.PUBLISHED);
    addCat(p8, catCelulares);

    Image i8a = img("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400&q=80", "Smartphone negro");
    Image i8b = img("https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=400&q=80", "Smartphone blanco");

    ProductVariant p8v1 = variant(p8,"StarX Alpha - Negro 128GB","AMOLED 6.5\", 50MP, 5000mAh, carga 67W.",new BigDecimal("329999"),"CEL-STX-BLK-128","cel-stx-blk-128",10);
    addOpt(p8v1,attrColor,cNegro); addOpt(p8v1,attrStorage,s128);
    addImg(p8, p8v1, i8a, 1);

    ProductVariant p8v2 = variant(p8,"StarX Alpha - Negro 256GB","AMOLED 6.5\", 50MP, 5000mAh, carga 67W.",new BigDecimal("389999"),"CEL-STX-BLK-256","cel-stx-blk-256",7);
    addOpt(p8v2,attrColor,cNegro); addOpt(p8v2,attrStorage,s256);
    addImg(p8, p8v2, i8a, 1);

    ProductVariant p8v3 = variant(p8,"StarX Alpha - Blanco 256GB","AMOLED 6.5\", 50MP, 5000mAh, carga 67W.",new BigDecimal("389999"),"CEL-STX-WHT-256","cel-stx-wht-256",5);
    addOpt(p8v3,attrColor,cBlanco); addOpt(p8v3,attrStorage,s256);
    addImg(p8, p8v3, i8b, 1);

    // ── 9. Auriculares Wireless Pro ───────────────
    Product p9 = prod("Auriculares Wireless Pro", Product.PublicationStatus.PUBLISHED);
    addCat(p9, catAudifonos);

    Image i9a = img("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400&q=80", "Auriculares negros");
    Image i9b = img("https://images.unsplash.com/photo-1572536147248-ac59a8abfa4b?w=400&q=80", "Auriculares blancos");

    ProductVariant p9v1 = variant(p9,"Wireless Pro - Negro BT","ANC activo, 30hs batería, drivers 40mm.",new BigDecimal("59999"),"AUD-WRL-BLK-BT","aud-wrl-blk-bt",12);
    addOpt(p9v1,attrColor,cNegro); addOpt(p9v1,attrConex,conBT);
    addImg(p9, p9v1, i9a, 1);

    ProductVariant p9v2 = variant(p9,"Wireless Pro - Blanco BT","ANC activo, 30hs batería, drivers 40mm.",new BigDecimal("59999"),"AUD-WRL-WHT-BT","aud-wrl-wht-bt",8);
    addOpt(p9v2,attrColor,cBlanco); addOpt(p9v2,attrConex,conBT);
    addImg(p9, p9v2, i9b, 1);

    ProductVariant p9v3 = variant(p9,"Wireless Pro - Negro USB-C","Modo pasivo cable USB-C, sin batería necesaria.",new BigDecimal("44999"),"AUD-WRL-BLK-UC","aud-wrl-blk-uc",6);
    addOpt(p9v3,attrColor,cNegro); addOpt(p9v3,attrConex,conUSBC);
    addImg(p9, p9v3, i9a, 1);

    // ── 10. Remera Deportiva DryFit (DELETED → papelera) ──
    Product p10 = prod("Remera Deportiva DryFit", Product.PublicationStatus.DELETED);
    addCat(p10, catRemeras);

    Image i10a = img("https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400&q=80", "Remera deportiva azul");
    Image i10b = img("https://images.unsplash.com/photo-1603252109303-2751441dd157?w=400&q=80", "Remera deportiva roja");

    ProductVariant p10v1 = variant(p10,"DryFit - Azul S","Tela técnica transpirable, corte slim.",new BigDecimal("8999"),"REM-DRY-BLU-S","rem-dry-blu-s",0);
    p10v1.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(p10v1,attrColor,cAzul); addOpt(p10v1,attrTalleRopa,tS);
    addImg(p10, p10v1, i10a, 1);

    ProductVariant p10v2 = variant(p10,"DryFit - Rojo M","Tela técnica transpirable, corte slim.",new BigDecimal("8999"),"REM-DRY-RED-M","rem-dry-red-m",0);
    p10v2.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(p10v2,attrColor,cRojo); addOpt(p10v2,attrTalleRopa,tM);
    addImg(p10, p10v2, i10b, 1);

    ProductVariant p10v3 = variant(p10,"DryFit - Verde L","Tela técnica transpirable, corte slim.",new BigDecimal("8999"),"REM-DRY-GRN-L","rem-dry-grn-l",0);
    p10v3.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(p10v3,attrColor,cVerde); addOpt(p10v3,attrTalleRopa,tL);
    addImg(p10, p10v3, i10a, 1);

    // ── Variantes sueltas DELETED (producto padre activo) ──

    // De Remera Básica: color descontinuado
    ProductVariant vs1 = variant(p1,"Remera Básica - Rosado XS","Edición limitada descontinuada.",new BigDecimal("4999"),"REM-BAS-PNK-XS","rem-bas-pnk-xs",0);
    vs1.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(vs1,attrColor,cRosado); addOpt(vs1,attrTalleRopa,tXS);

    // Del Teclado Lofree: Blue switch descontinuado
    ProductVariant vs2 = variant(p5,"Flow 2 - Blanco / Blue Switch","Versión descontinuada por feedback de ruido.",new BigDecimal("159999"),"TEC-LF2-WHT-BLU","tec-lf2-wht-blu",0);
    vs2.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(vs2,attrColor,cBlanco); addOpt(vs2,attrSwitch,swBlue); addOpt(vs2,attrLayout,lay75);

    // Del Corolla: color descontinuado
    ProductVariant vs3 = variant(p6,"Corolla XEI - Rojo CVT","Color discontinuado para el mercado local.",new BigDecimal("33500000"),"TOY-COR-RED-CVT","toy-cor-red-cvt",0);
    vs3.setPublicationStatus(ProductVariant.PublicationStatus.DELETED);
    addOpt(vs3,attrColor,cRojo); addOpt(vs3,attrTrans,transAuto); addDec(vs3,attrCilindrada,new BigDecimal("1987"));

    em.flush();
    System.out.println("[DataSeeder] ✓ Seed completado: 10 productos, 33 variantes, 5 usuarios, 5 categorías raíz, 7 atributos.");
  }

  // ══════════════════════════════════════════════
  // HELPERS
  // ══════════════════════════════════════════════

  private Role role(String name) {
    Role r = new Role(name);
    em.persist(r);
    return r;
  }

  private User user(String name, String email, String password, String address, String phone, boolean active, Role role) {
    User u = new User(name, email, password, address, phone, active);
    em.persist(u);
    UserRole ur = new UserRole();
    ur.setRole(role);
    ur.setUser(u);
    em.persist(ur);
    return u;
  }

  private Category cat(String name, Category parent) {
    Category c = new Category(name, parent);
    em.persist(c);
    return c;
  }

  private Attribute attr(String name, Attribute.ValueType type, String unit, boolean filterable) {
    Attribute a = new Attribute(name, type, unit, filterable);
    em.persist(a);
    return a;
  }

  private AttributeOption opt(String name, int sort, Attribute attr) {
    AttributeOption o = new AttributeOption(name, sort, attr);
    em.persist(o);
    return o;
  }

  private void catAttr(Category cat, Attribute attr, boolean required) {
    CategoryAttribute ca = new CategoryAttribute(required, cat, attr);
    em.persist(ca);
  }

  private Image img(String url, String alt) {
    Image i = new Image(url, alt, false, new ArrayList<>());
    em.persist(i);
    return i;
  }

  private Product prod(String name, Product.PublicationStatus status) {
    Product p = new Product();
    p.setName(name);
    p.setPublicationStatus(status);
    em.persist(p);
    return p;
  }

  private void addCat(Product product, Category category) {
    ProductCategory pc = new ProductCategory();
    pc.setProduct(product);
    pc.setCategory(category);
    em.persist(pc);
  }

  private ProductVariant variant(Product product, String name, String description,
                                 BigDecimal price, String sku, String slug, int stock) {
    ProductVariant v = ProductVariant.builder()
      .name(name).description(description).price(price)
      .sku(sku).slug(slug).stock(stock)
      .publicationStatus(ProductVariant.PublicationStatus.PUBLISHED)
      .product(product)
      .build();
    product.addVariant(v);
    em.persist(v);
    return v;
  }

  private void addOpt(ProductVariant v, Attribute attr, AttributeOption opt) {
    VariantAttribute va = new VariantAttribute(null, null, opt, attr, v);
    v.addProductAttribute(va);
    em.persist(va);
  }

  private void addTxt(ProductVariant v, Attribute attr, String text) {
    VariantAttribute va = new VariantAttribute(null, text, null, attr, v);
    v.addProductAttribute(va);
    em.persist(va);
  }

  private void addDec(ProductVariant v, Attribute attr, BigDecimal value) {
    VariantAttribute va = new VariantAttribute(value, null, null, attr, v);
    v.addProductAttribute(va);
    em.persist(va);
  }

  private void addImg(Product product, ProductVariant variant, Image image, int order) {
    ProductImage pi = new ProductImage(order, product, image, variant);
    variant.getProductsImages().add(pi);
    em.persist(pi);
  }
}
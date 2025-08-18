package com.ybcoding.tajir.core.util

enum class Routes(
    val endpoint: String,
    val type: RouteType = RouteType.GET,
    val baseUrls: BaseUrls = BaseUrls.MY_API
) {
    // Auth Routes
    LOGIN("user/login", RouteType.POST),
    SIGNUP("user/register", RouteType.POST),
    LOGOUT("user/logout?token={token}", RouteType.POST),
    PRODUCT_SET_FAVORITE("favorite", RouteType.POST),

    // User Routes
    USER("user"),
    USER_UPDATE("user", RouteType.PATCH),
    USER_DELETE("user", RouteType.DELETE),

    // Password Routes
    PASSWORD_FORGOT("password/send", RouteType.POST),
    PASSWORD_CODE_CHECK("password/check", RouteType.POST),
    PASSWORD_RESET("password/reset", RouteType.POST),

    // Product Routes
    PRODUCTS("products/{category}/{type}", RouteType.GET),
    PRODUCTS_AUTH("products/auth", RouteType.GET),
    PRODUCTS_FAVORITES("favorite", RouteType.GET),
    PRODUCTS_SEARCH("search", RouteType.GET),
    PRODUCT("products/{id}", RouteType.GET),
    PRODUCT_AUTH("products/{id}/auth", RouteType.GET),
    PRODUCT_UPDATE("products/{id}/update", RouteType.PATCH),

    // Cart Routes
    CART("cart", RouteType.GET),
    CART_ADD_PRODUCT("cart/add", RouteType.POST),
    CART_REMOVE_VARIANT("cart/remove", RouteType.POST),
    CART_EDIT_VARIANT("cart/edit", RouteType.POST),
    CART_CHECKOUT("cart/checkout", RouteType.POST),

    // Order Routes
    ORDERS("orders", RouteType.GET),
    ORDER("orders/{order}", RouteType.GET),
    ORDER_UPDATE("orders/{order}", RouteType.PATCH),
    ORDER_UPDATE_ADDRESS("orders/{order}?address={address}", RouteType.PATCH),
    PLACE("orders/{order}/place", RouteType.POST),
    ADD_ADDRESS("shipping_address", RouteType.POST),
    GET_RATINGS("rating", RouteType.GET),

    // History
    GET_HISTORY("history", RouteType.GET),
    ADD_TO_HISTORY("history", RouteType.POST),


    // Mapbox geocoding
    GEOCODING(
        "search/geocode/v6/forward?access_token={token}&q={query}&type=address&autocomplete=true",
        RouteType.GET,
        BaseUrls.MAPBOX_API
    ),
    CATEGORIES(
        "category",
        RouteType.GET,
        BaseUrls.MY_API
    ),
}
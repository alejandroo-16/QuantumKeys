// package com.fpmislata.daw1.quantumkeys.common.ioc;

// import com.fpmislata.daw1.quantumkeys.domain.service.CartService;
// import com.fpmislata.daw1.quantumkeys.domain.service.impl.CartServiceImpl;
// import com.fpmislata.daw1.quantumkeys.persistance.dao.CartDao;
// import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.CartDaoImpl;
// import com.fpmislata.daw1.quantumkeys.persistance.repository.CartRepository;
// import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.CartRepositoryImpl;

// public class CartIoc {
//     private static CartService cartService;
//     private static CartRepository cartRepository;
//     private static CartDao cartDao;

//     public static CartService createService() {
//         if (cartService == null) {
//             cartService = new CartServiceImpl(createRepository());
//         }
//         return cartService;
//     }

//     public static CartRepository createRepository() {
//         if (cartRepository == null) {
//             cartRepository = new CartRepositoryImpl(createDao());
//         }
//         return cartRepository;
//     }

//     public static CartDao createDao() {
//         if (cartDao == null) {
//             cartDao = new CartDaoImpl();
//         }
//         return cartDao;
//     }
// }

// package com.fpmislata.daw1.quantumkeys.common.ioc;

// import com.fpmislata.daw1.quantumkeys.domain.service.ItemCartService;
// import com.fpmislata.daw1.quantumkeys.domain.service.impl.ItemCartServiceImpl;
// import com.fpmislata.daw1.quantumkeys.persistance.dao.ItemCartDao;
// import com.fpmislata.daw1.quantumkeys.persistance.dao.impl.ItemCartDaoImpl;
// import com.fpmislata.daw1.quantumkeys.persistance.repository.ItemCartRepository;
// import com.fpmislata.daw1.quantumkeys.persistance.repository.impl.ItemCartRepositoryImpl;

// public class ItemCartIoc {
//     private static ItemCartService itemCartService;
//     private static ItemCartRepository itemCartRepository;
//     private static ItemCartDao itemCartDao;

//     public static ItemCartService createService() {
//         if (itemCartService == null) {
//             itemCartService = new ItemCartServiceImpl(createRepository());
//         }
//         return itemCartService;
//     }

//     public static ItemCartRepository createRepository() {
//         if (itemCartRepository == null) {
//             itemCartRepository = new ItemCartRepositoryImpl(createDao());
//         }
//         return itemCartRepository;
//     }

//     public static ItemCartDao createDao() {
//         if (itemCartDao == null) {
//             itemCartDao = new ItemCartDaoImpl();
//         }
//         return itemCartDao;
//     }
// }

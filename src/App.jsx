import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';

// Import Layout Components
import Header from './components/layout/Header';
import Footer from './components/layout/Footer';
import AdminLayout from './components/layout/AdminLayout';

// Import Page Components
import LoginPage from './pages/LoginPage';
import SignUpPage from './pages/SignUpPage';
import ForgotPasswordPage from './pages/ForgotPasswordPage';
import ShoppingCartPage from './pages/ShoppingCartPage';
import ContactUsPage from './pages/ContactUsPage';
import DashboardPage from './pages/DashboardPage'; // User Dashboard
import AdminDashboardPage from './pages/AdminDashboardPage'; 

// --- Main Layout Component for Public Pages ---
const MainLayout = ({ children }) => (
    <>
        <Header />
        {children}
        <Footer />
    </>
);

const App = () => {
    return (
        <Router>
            <Routes>
                {/* -------------------- ADMIN ROUTE (Separate Layout) -------------------- */}
                <Route path="/admin" element={<AdminLayout><AdminDashboardPage /></AdminLayout>} />

                {/* -------------------- PUBLIC & ACCOUNT ROUTES (Main Layout) -------------------- */}
                
                {/* Placeholder for Home and Products pages */}
                <Route path="/" element={<MainLayout> <p className="content-wrapper" style={{minHeight: '40vh', textAlign: 'center', paddingTop: '50px'}}>Welcome to Lazappe Store Home Page!</p> </MainLayout>} />
                <Route path="/products" element={<MainLayout> <p className="content-wrapper" style={{minHeight: '40vh', textAlign: 'center', paddingTop: '50px'}}>Products Listing Page Placeholder</p> </MainLayout>} />
                
                {/* Authentication Pages */}
                <Route path="/login" element={<MainLayout><LoginPage /></MainLayout>} />
                <Route path="/signup" element={<MainLayout><SignUpPage /></MainLayout>} />
                <Route path="/forgot-password" element={<MainLayout><ForgotPasswordPage /></MainLayout>} />
                
                {/* Commerce/Info Pages */}
                <Route path="/cart" element={<MainLayout><ShoppingCartPage /></MainLayout>} />
                <Route path="/contacts" element={<MainLayout><ContactUsPage /></MainLayout>} />

                {/* User Account Pages */}
                <Route path="/account/*" element={<MainLayout><DashboardPage /></MainLayout>} />
                
                {/* 404 Route */}
                <Route path="*" element={<MainLayout><p className="content-wrapper" style={{minHeight: '40vh', textAlign: 'center', paddingTop: '50px'}}>404 - Page Not Found</p></MainLayout>} />
            </Routes>
        </Router>
    );
};

export default App;
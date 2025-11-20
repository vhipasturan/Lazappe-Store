import React from 'react';

const Header = () => {
  return (
    <header className="main-header">
      <div className="header-content">
        <a href="/" className="logo">
          <img src="/lazappe-store-logo.png" alt="Lazappe Store Logo" />
        </a>

        <div className="search-container">
          <input type="text" placeholder="Search products, brands, and more..." />
          <button><i className="fas fa-search" /></button>
        </div>

        <nav className="nav-links">
          <a href="/" className="active">Home</a>
          <a href="/products">Products</a>
          <a href="/about">About</a>
          <a href="/contacts">Contacts</a>
        </nav>

        <div className="user-actions">
          <a href="/login" className="account-btn">
            <i className="fas fa-user" />
            <span>Account</span>
          </a>
          <a href="/cart" className="cart-btn">
            <i className="fas fa-shopping-cart" />
            <span className="cart-count">3</span>
          </a>
        </div>
      </div>
    </header>
  );
};

export default Header;

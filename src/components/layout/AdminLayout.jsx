import React from 'react';

const AdminLayout = ({ children }) => {
  return (
    <div className="admin-layout">
      <header style={{padding: '16px', background: '#111', color: '#fff'}}>Admin Panel</header>
      <main style={{padding: '24px'}}>{children}</main>
    </div>
  );
};

export default AdminLayout;

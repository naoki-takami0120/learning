<?php

use Illuminate\Support\Facades\Auth;

it('registers a user', function () {
    visit('/register')
        ->fill('name', 'Naoki Takami')
        ->fill('email', 'test@exmaple.com')
        ->fill('password', 'password123!')
        ->click('Create Account')
        ->assertRoute('idea.index');

    $this->assertAuthenticated();

    expect(Auth::user())->toMatchArray([
        'name' => 'Naoki Takami',
        'email' => 'test@exmaple.com',
    ]);
});

it('requires a valid email', function () {
    visit('/register')
        ->fill('name', 'Naoki Takami')
        ->fill('email', '123')
        ->fill('password', 'password123!')
        ->click('Create Account')
        ->assertPathIs('/register');
});
